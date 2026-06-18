package com.neobank360.service;

import com.neobank360.entity.Account;
import com.neobank360.entity.User;
import com.neobank360.repository.AccountRepository;
import com.neobank360.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepo;
    private final UserRepository userRepo;
    private final DocumentStorageService storageService;

    @Transactional
    public void createAccount(
            String email,
            String gender,
            String address,
            MultipartFile panFile,
            MultipartFile aadharFile,
            MultipartFile addressFile
    ) {

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (accountRepo.existsByUser(user)) {
            throw new RuntimeException("Account already exists");
        }

        Account account = new Account();
        account.setUser(user);
        account.setAccountNumber(user.getAccountNumber());
        account.setAccountType(user.getAccountType());
        account.setPanNumber(user.getPanNumber());
        account.setAadharNumber(user.getAadharNumber());
        account.setGender(gender);
        account.setAddress(address);

        accountRepo.save(account);

        storageService.save(account, panFile, aadharFile, addressFile);
    }
    public List<Account> getAccountsForUser(String email) {

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return accountRepo.findAllByUser(user);
    }
    @Transactional
    public void approveAccount(Long accountId) {

        Account account = accountRepo.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if ("ACTIVE".equals(account.getStatus())) {
            throw new RuntimeException("Account already approved");
        }

        account.setStatus("ACTIVE");
        accountRepo.save(account);
    }
}