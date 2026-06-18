package com.neobank360.repository;

import com.neobank360.entity.Account;
import com.neobank360.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {

    Optional<Account> findByUser(User user);

    boolean existsByUser(User user);

    Optional<Account> findByAccountNumber(String accountNumber);

    boolean existsByAccountNumber(String accountNumber);

    List<Account> findAllByUser(User user);

    List<Account> findByStatus(String status);

    long countByStatus(String status);
}