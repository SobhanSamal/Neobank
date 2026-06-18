package com.neobank360.service;

import com.neobank360.entity.Account;
import com.neobank360.entity.AccountDocument;
import com.neobank360.repository.AccountDocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
@RequiredArgsConstructor
public class DocumentStorageService {

    private static final String BASE_DIR = "C:/Users/sobhan.TRN/Neo_Bank_360/uploads/accounts";

    private final AccountDocumentRepository documentRepo;

    public void save(
            Account account,
            MultipartFile panFile,
            MultipartFile aadharFile,
            MultipartFile addressFile
    ) {

        try {
            Path accountDir = Paths.get(BASE_DIR + account.getId());
            Files.createDirectories(accountDir);
            Files.createDirectories(accountDir);

            saveOne(account, "PAN", panFile, accountDir);
            saveOne(account, "AADHAAR", aadharFile, accountDir);
            saveOne(account, "ADDRESS", addressFile, accountDir);

        } catch (IOException e) {
            throw new RuntimeException("Failed to store documents", e);
        }
    }

    private void saveOne(
            Account account,
            String type,
            MultipartFile file,
            Path dir
    ) throws IOException {

        String filename = type.toLowerCase() + "_" + file.getOriginalFilename();
        Path filePath = dir.resolve(filename);

        file.transferTo(filePath.toFile());

        documentRepo.save(
                new AccountDocument(
                        account,
                        type,
                        filePath.toString()
                )
        );
    }
}