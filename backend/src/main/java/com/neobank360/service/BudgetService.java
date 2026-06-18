package com.neobank360.service;

import com.neobank360.dto.BudgetSummaryDTO;
import com.neobank360.entity.Budget;
import com.neobank360.entity.Transaction;
import com.neobank360.repository.BudgetRepository;
import com.neobank360.repository.TransactionRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class BudgetService {

    private final BudgetRepository budgetRepository;
    private final TransactionRepository transactionRepository;

    public BudgetService(
            BudgetRepository budgetRepository,
            TransactionRepository transactionRepository
    ) {
        this.budgetRepository = budgetRepository;
        this.transactionRepository = transactionRepository;
    }

    // ✅ GET BUDGET SUMMARY
    @Transactional(readOnly = true)
    public List<BudgetSummaryDTO> getBudgetSummary(
            Long userId,
            String month
    ) {

        // ✅ 1. Validate YYYY-MM format
        LocalDate startDate;
        LocalDate endDate;

        try {
            startDate = LocalDate.parse(month + "-01");
            endDate = startDate.withDayOfMonth(
                    startDate.lengthOfMonth()
            );

        } catch (Exception e) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid month format. Use YYYY-MM"
            );
        }

        // ✅ 2. Fetch budgets
        List<Budget> budgets =
                budgetRepository.findByUserIdAndBudgetMonth(
                        userId,
                        startDate
                );

        if (budgets.isEmpty()) {
            return List.of();
        }

        // ✅ 3. Fetch transactions
        List<Transaction> transactions =
                transactionRepository
                        .findBySender_User_IdOrReceiver_User_IdAndTransactionDateBetween(
                                userId,
                                userId,
                                startDate.atStartOfDay(),
                                endDate.atTime(23, 59, 59)
                        );

        // ✅ 4. Aggregate spending by category
        Map<String, BigDecimal> spendingByCategory =
                new HashMap<>();

        for (Transaction txn : transactions) {

            // ✅ ONLY count outgoing money
            if (!txn.getSender()
                    .getUser()
                    .getId()
                    .equals(userId)) {

                continue;
            }

            String category =
                    CategoryMapper.mapDescription(
                            txn.getDescription()
                    );

            spendingByCategory.put(
                    category,
                    spendingByCategory
                            .getOrDefault(
                                    category,
                                    BigDecimal.ZERO
                            )
                            .add(txn.getAmount())
            );
        }

        // ✅ 5. Build response
        return budgets.stream().map(budget -> {

            String category =
                    budget.getCategory().name();

            BigDecimal spent =
                    spendingByCategory.getOrDefault(
                            category,
                            BigDecimal.ZERO
                    );

            BigDecimal remaining =
                    budget.getLimitAmount()
                            .subtract(spent);

            double utilization =
                    budget.getLimitAmount()
                            .compareTo(BigDecimal.ZERO) == 0

                    ? 0

                    : spent.divide(
                                budget.getLimitAmount(),
                                4,
                                RoundingMode.HALF_UP
                        )
                        .multiply(BigDecimal.valueOf(100))
                        .doubleValue();

            return new BudgetSummaryDTO(
                    category,
                    budget.getLimitAmount(),
                    spent,
                    remaining,
                    utilization
            );

        }).collect(Collectors.toList());
    }
}