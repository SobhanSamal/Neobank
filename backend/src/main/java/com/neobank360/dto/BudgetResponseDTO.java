package com.neobank360.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class BudgetResponseDTO {

    private Long id;
    private String category;
    private LocalDate budgetMonth;
    private BigDecimal limitAmount;

    public BudgetResponseDTO(
            Long id,
            String category,
            LocalDate budgetMonth,
            BigDecimal limitAmount) {

        this.id = id;
        this.category = category;
        this.budgetMonth = budgetMonth;
        this.limitAmount = limitAmount;
    }

    public Long getId() { return id; }
    public String getCategory() { return category; }
    public LocalDate getBudgetMonth() { return budgetMonth; }
    public BigDecimal getLimitAmount() { return limitAmount; }
}