package com.neobank360.dto;

import java.math.BigDecimal;

public class BudgetSummaryDTO {

    private String category;
    private BigDecimal limitAmount;
    private BigDecimal spentAmount;
    private BigDecimal remainingAmount;
    private Double utilizationPercentage;

    public BudgetSummaryDTO(
            String category,
            BigDecimal limitAmount,
            BigDecimal spentAmount,
            BigDecimal remainingAmount,
            Double utilizationPercentage) {

        this.category = category;
        this.limitAmount = limitAmount;
        this.spentAmount = spentAmount;
        this.remainingAmount = remainingAmount;
        this.utilizationPercentage = utilizationPercentage;
    }

    public String getCategory() { return category; }
    public BigDecimal getLimitAmount() { return limitAmount; }
    public BigDecimal getSpentAmount() { return spentAmount; }
    public BigDecimal getRemainingAmount() { return remainingAmount; }
    public Double getUtilizationPercentage() { return utilizationPercentage; }
}