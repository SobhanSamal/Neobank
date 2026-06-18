package com.neobank360.entity;

import com.neobank360.entity.enums.Category;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(
    name = "budgets",
    uniqueConstraints = @UniqueConstraint(
        name = "uq_budget",
        columnNames = {"user_id", "category", "budget_month"}
    )
)
public class Budget {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Category category;

    /**
     * Always store as first day of month (YYYY-MM-01)
     */
    @Column(name = "budget_month", nullable = false)
    private LocalDate budgetMonth;

    @Column(name = "limit_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal limitAmount;

    @Column(name = "created_at", updatable = false)
    private Instant createdAt;

    // ✅ AUTO timestamp
    @PrePersist
    public void prePersist() {
        this.createdAt = Instant.now();
    }

    // ✅ GETTERS & SETTERS
    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public Category getCategory() {
        return category;
    }

    public LocalDate getBudgetMonth() {
        return budgetMonth;
    }

    public BigDecimal getLimitAmount() {
        return limitAmount;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public void setBudgetMonth(LocalDate budgetMonth) {
        this.budgetMonth = budgetMonth != null
                ? budgetMonth.withDayOfMonth(1) // ✅ enforce first day
                : null;
    }

    public void setLimitAmount(BigDecimal limitAmount) {
        this.limitAmount = limitAmount;
    }
}
