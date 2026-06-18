package com.neobank360.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(
    name = "bills",
    uniqueConstraints = @UniqueConstraint(
        name = "uq_bill",
        columnNames = {"user_id", "biller_name", "bill_year", "bill_month"}
    )
)
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "biller_name", nullable = false)
    private String billerName;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;

    /**
     * DB-generated columns (must exist in DB)
     */
    @Column(name = "bill_year", insertable = false, updatable = false)
    private Integer billYear;

    @Column(name = "bill_month", insertable = false, updatable = false)
    private Integer billMonth;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.PENDING;

    @Column(name = "created_at", updatable = false)
    private Instant createdAt;

    public enum Status {
        PENDING,
        PAID,
        OVERDUE
    }

    // ✅ AUTO timestamp
    @PrePersist
    public void prePersist() {
        this.createdAt = Instant.now();
    }

    // ✅ GETTERS & SETTERS
    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public String getBillerName() { return billerName; }
    public BigDecimal getAmount() { return amount; }
    public LocalDate getDueDate() { return dueDate; }
    public Integer getBillYear() { return billYear; }
    public Integer getBillMonth() { return billMonth; }
    public Status getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }

    public void setId(Long id) { this.id = id; }
    public void setUserId(Long userId) { this.userId = userId; }
    public void setBillerName(String billerName) { this.billerName = billerName; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public void setStatus(Status status) { this.status = status; }
}
