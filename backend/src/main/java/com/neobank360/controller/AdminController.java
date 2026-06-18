package com.neobank360.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.neobank360.entity.Account;
import com.neobank360.entity.Transaction;
import com.neobank360.repository.AccountRepository;
import com.neobank360.repository.TransactionRepository;
import com.neobank360.service.AccountService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final AccountRepository accountRepo;
    private final TransactionRepository transactionRepo;
    private final AccountService accountService; // ✅ FIX

    /* ✅ Get all accounts */
    @GetMapping("/accounts")
    public List<Account> getAllAccounts() {
        return accountRepo.findAll();
    }

    /* ✅ Get all transactions */
    @GetMapping("/transactions")
    public List<Transaction> getAllTransactions() {
        return transactionRepo.findAll();
    }

    /* ✅ ADMIN APPROVAL */
    @PutMapping("/accounts/{accountId}/approve")
    public ResponseEntity<String> approveAccount(
            @PathVariable Long accountId) {

        accountService.approveAccount(accountId);
        return ResponseEntity.ok("Account approved successfully ✅");
    }
}