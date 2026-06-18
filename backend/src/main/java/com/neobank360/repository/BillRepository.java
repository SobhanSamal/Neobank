package com.neobank360.repository;

import com.neobank360.entity.Bill;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BillRepository extends JpaRepository<Bill, Long> {
    Optional<Bill> findByUserIdAndBillerNameAndBillYearAndBillMonth(
            Long userId,
            String billerName,
            Integer billYear,
            Integer billMonth
    );

    List<Bill> findByUserId(Long userId);

    List<Bill> findByUserIdAndStatus(Long userId, Bill.Status status);
}
