package com.neobank360.repository;

import com.neobank360.entity.AccountDocument;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountDocumentRepository
        extends JpaRepository<AccountDocument, Long> {
}