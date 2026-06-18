package com.neobank360.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "accounts")
public class Account {

    public Account(Long id, String accountNumber, double balance, String accountType, String gender, String panNumber,
			String aadharNumber, String address, String status, User user, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.accountNumber = accountNumber;
		this.balance = balance;
		this.accountType = accountType;
		this.gender = gender;
		this.panNumber = panNumber;
		this.aadharNumber = aadharNumber;
		this.address = address;
		this.status = status;
		this.user = user;
		this.createdAt = createdAt;
	}

	public Long getId() {
		return id;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public double getBalance() {
		return balance;
	}

	public String getAccountType() {
		return accountType;
	}

	public String getGender() {
		return gender;
	}

	public String getPanNumber() {
		return panNumber;
	}

	public String getAadharNumber() {
		return aadharNumber;
	}

	public String getAddress() {
		return address;
	}

	public String getStatus() {
		return status;
	}

	public User getUser() {
		return user;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public void setPanNumber(String panNumber) {
		this.panNumber = panNumber;
	}

	public void setAadharNumber(String aadharNumber) {
		this.aadharNumber = aadharNumber;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String accountNumber;

    @Column(nullable = false)
    private double balance;

    @Column(nullable = false)
    private String accountType;

    @Column(nullable = false)
    private String gender;

    @Column(nullable = false)
    private String panNumber;

    @Column(nullable = false)
    private String aadharNumber;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private String status; // PENDING / ACTIVE

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public Account() {} // ✅ JPA requirement

    @PrePersist
    void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.status = "PENDING";
        this.balance = 0.0;
    }

    // ✅ getters & setters (unchanged)
}

