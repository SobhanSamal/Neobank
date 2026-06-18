package com.neobank360.entity;

import java.time.LocalDateTime;
import java.util.Random;

import jakarta.persistence.*;

@Entity
@Table(
    name = "users",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = "email"),
        @UniqueConstraint(columnNames = "mobileNumber"),
        @UniqueConstraint(columnNames = "panNumber"),
        @UniqueConstraint(columnNames = "aadharNumber"),
        @UniqueConstraint(columnNames = "username"),
        @UniqueConstraint(columnNames = "accountNumber")
    }
)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /* ---------- BASIC INFO ---------- */
    private String firstName;
    private String lastName;
    private String gender;

    @Column(unique = true)
    private String email;

    private String address;

    /* ---------- ACCOUNT INFO ---------- */
    @Column(name = "account_type")
    private String accountType;

    @Column(unique = true)
    private String mobileNumber;

    @Column(unique = true)
    private String panNumber;

    @Column(unique = true)
    private String aadharNumber;

    @Column(unique = true)
    private String username;

    private String password;

    @Column(unique = true)
    private String accountNumber;

    private String role;
    private double balance;
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();

        if (this.username == null || this.username.isBlank()) {
            String baseName = "";
            if (firstName != null) baseName += firstName;
            if (lastName != null) baseName += lastName;

            this.username = generateUsername(baseName);
        }
    }

    private static String generateUsername(String name) {
        return name.toLowerCase().replaceAll("\\s+", "")
                + (1000 + new Random().nextInt(9000));
    }

    public User() {}

    public User(
        Long id,
        String firstName,
        String lastName,
        String gender,
        String email,
        String address,
        String accountType,
        String mobileNumber,
        String panNumber,
        String aadharNumber,
        String username,
        String password,
        String accountNumber,
        String role,
        double balance
    ) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.email = email;
        this.address = address;
        this.accountType = accountType;
        this.mobileNumber = mobileNumber;
        this.panNumber = panNumber;
        this.aadharNumber = aadharNumber;
        this.username = username;
        this.password = password;
        this.accountNumber = accountNumber;
        this.role = role;
        this.balance = balance;
    }

    public Long getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getGender() { return gender; }
    public String getEmail() { return email; }
    public String getAddress() { return address; }
    public String getAccountType() { return accountType; }
    public String getMobileNumber() { return mobileNumber; }
    public String getPanNumber() { return panNumber; }
    public String getAadharNumber() { return aadharNumber; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getAccountNumber() { return accountNumber; }
    public String getRole() { return role; }
    public double getBalance() { return balance; }
    public LocalDateTime getCreatedAt() { return createdAt; }
 
    public void setId(Long id) { this.id = id; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setGender(String gender) { this.gender = gender; }
    public void setEmail(String email) { this.email = email; }
    public void setAddress(String address) { this.address = address; }
    public void setAccountType(String accountType) { this.accountType = accountType; }
    public void setMobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; }
    public void setPanNumber(String panNumber) { this.panNumber = panNumber; }
    public void setAadharNumber(String aadharNumber) { this.aadharNumber = aadharNumber; }
    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public void setRole(String role) { this.role = role; }
    public void setBalance(double balance) { this.balance = balance; }
}