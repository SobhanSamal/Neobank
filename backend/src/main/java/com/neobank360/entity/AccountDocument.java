package com.neobank360.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "account_documents")
public class AccountDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    @Column(nullable = false)
    private String documentType; // PAN, AADHAAR, ADDRESS

    @Column(nullable = false)
    private String filePath;

    @Column(nullable = false)
    private LocalDateTime uploadedAt;

    protected AccountDocument() {}

    public AccountDocument(Account account, String documentType, String filePath) {
        this.account = account;
        this.documentType = documentType;
        this.filePath = filePath;
        this.uploadedAt = LocalDateTime.now();
    }
}