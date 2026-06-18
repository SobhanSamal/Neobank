package com.neobank360.controller;

import com.neobank360.entity.Transaction;
import com.neobank360.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping("/transfer")
    public Map<String, String> transfer(
            @RequestParam String senderAccountNo,
            @RequestParam String receiverAccountNo,
            @RequestParam BigDecimal amount
    ) {
        return transactionService.transfer(
                senderAccountNo,
                receiverAccountNo,
                amount
        );
    }

    @GetMapping("/account/{accountId}")
    public List<Transaction> getAccountTransactions(
            @PathVariable Long accountId
    ) {
        return transactionService.getTransactionsForAccount(accountId);
    }
}