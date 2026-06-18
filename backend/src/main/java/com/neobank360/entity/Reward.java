package com.neobank360.entity;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "rewards")
public class Reward {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false, unique = true)
    private Long userId;

    @Column(name = "points_balance", nullable = false)
    private Integer pointsBalance = 0;

    @Column(name = "last_updated")
    private Instant lastUpdated;

    // ✅ AUTO timestamp
    @PrePersist
    @PreUpdate
    public void updateTimestamp() {
        this.lastUpdated = Instant.now();
    }

    // ✅ GETTERS & SETTERS
    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public Integer getPointsBalance() { return pointsBalance; }
    public Instant getLastUpdated() { return lastUpdated; }

    public void setId(Long id) { this.id = id; }
    public void setUserId(Long userId) { this.userId = userId; }
    public void setPointsBalance(Integer pointsBalance) { this.pointsBalance = pointsBalance; }
}