package com.neobank360.repository;

import com.neobank360.entity.Budget;
import com.neobank360.entity.enums.Category;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;
import java.util.List;

public interface BudgetRepository extends JpaRepository<Budget, Long> {

    Optional<Budget> findByUserIdAndCategoryAndBudgetMonth(
            Long userId,
            Category category,
            LocalDate budgetMonth
    );

    List<Budget> findByUserId(Long userId);

    List<Budget> findByUserIdAndBudgetMonth(Long userId, LocalDate budgetMonth);
}