package com.neobank360.controller;

import com.neobank360.entity.Account;
import com.neobank360.service.AccountService;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping(
        value = "/create",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<?> createAccount(
            Authentication authentication,
            @RequestParam String address,
            @RequestParam String dob,
            @RequestParam String gender,
            @RequestParam MultipartFile panFile,
            @RequestParam MultipartFile aadharFile,
            @RequestParam MultipartFile addressFile
    ) {
        String email = authentication.getName();

        accountService.createAccount(
                email,
                gender,
                address,
                panFile,
                aadharFile,
                addressFile
        );

        return ResponseEntity.ok("Account created successfully");
    }
    @GetMapping
    public List<Account> getMyAccounts(Authentication authentication) {

        String email = authentication.getName();
        return accountService.getAccountsForUser(email);
    }
}