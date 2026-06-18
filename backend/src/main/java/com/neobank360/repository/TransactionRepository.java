package com.neobank360.repository;

import com.neobank360.entity.Account;
import com.neobank360.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // ✅ Get transactions for account
    List<Transaction> findBySenderOrReceiver(Account sender, Account receiver);

    // ✅ Latest transactions
    List<Transaction> findAllByOrderByTransactionDateDesc();

    // ✅ ✅ CORRECT METHOD (fix)
    List<Transaction> findBySender_User_IdOrReceiver_User_IdAndTransactionDateBetween(
            Long senderUserId,
            Long receiverUserId,
            LocalDateTime start,
            LocalDateTime end
    );
}
