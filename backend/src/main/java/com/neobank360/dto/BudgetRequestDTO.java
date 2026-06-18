package com.neobank360.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public class BudgetRequestDTO {

    @NotBlank(message = "Category is required")
    private String category;

    @NotNull(message = "Budget month is required")
    private LocalDate budgetMonth;

    @NotNull(message = "Limit amount is required")
    @Positive(message = "Limit amount must be greater than 0")
    private BigDecimal limitAmount;

    // ✅ Default constructor (required for JSON binding)
    public BudgetRequestDTO() {
    }

    // ✅ Getters
    public String getCategory() {
        return category;
    }

    public LocalDate getBudgetMonth() {
        return budgetMonth;
    }

    public BigDecimal getLimitAmount() {
        return limitAmount;
    }

    // ✅ Setters
    public void setCategory(String category) {
        this.category = category;
    }

    public void setBudgetMonth(LocalDate budgetMonth) {
        this.budgetMonth = budgetMonth;
    }

    public void setLimitAmount(BigDecimal limitAmount) {
        this.limitAmount = limitAmount;
    }
}