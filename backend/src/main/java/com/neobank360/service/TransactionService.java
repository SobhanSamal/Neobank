package com.neobank360.service;

import com.neobank360.entity.*;
import com.neobank360.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final AccountRepository accountRepo;
    private final TransactionRepository transactionRepo;

    @Transactional
    public Map<String, String> transfer(
            String senderAccountNo,
            String receiverAccountNo,
            BigDecimal amount
    ) {

        Account sender = accountRepo.findByAccountNumber(senderAccountNo)
                .orElseThrow(() -> new RuntimeException("Sender account not found"));

        Account receiver = accountRepo.findByAccountNumber(receiverAccountNo)
                .orElseThrow(() -> new RuntimeException("Receiver account not found"));

        if (!"ACTIVE".equals(sender.getStatus())) {
            throw new RuntimeException("Sender account is not active");
        }

        if (sender.getBalance() < amount.doubleValue()) {
            throw new RuntimeException("Insufficient balance ❌");
        }

        sender.setBalance(sender.getBalance() - amount.doubleValue());
        receiver.setBalance(receiver.getBalance() + amount.doubleValue());

        accountRepo.save(sender);
        accountRepo.save(receiver);

        Transaction transaction = Transaction.builder()
                .sender(sender)
                .receiver(receiver)
                .amount(amount)
                .type("TRANSFER")
                .description("Account transfer")
                .build();

        transactionRepo.save(transaction);

        return Map.of("message", "Transfer successful ✅");
    }

    public List<Transaction> getTransactionsForAccount(Long accountId) {

        Account account = accountRepo.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        return transactionRepo.findBySenderOrReceiver(account, account);
    }
}