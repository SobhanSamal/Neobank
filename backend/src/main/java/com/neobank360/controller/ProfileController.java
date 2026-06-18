package com.neobank360.controller;

import com.neobank360.dto.UserProfileResponse;
import com.neobank360.entity.User;
import com.neobank360.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class ProfileController {

    private final UserRepository userRepository;

    @GetMapping
    public UserProfileResponse getProfile(Authentication authentication) {

        // JWT `sub` is email
        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return new UserProfileResponse(
                user.getFirstName(),
                user.getLastName(),
                user.getPanNumber(),
                user.getAadharNumber(),
                user.getAccountNumber()
        );
    }
}