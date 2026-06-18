package com.neobank360.controller;

import com.neobank360.dto.LoginDto;
import com.neobank360.dto.Register;
import com.neobank360.dto.RegisterResponse;
import com.neobank360.service.UserService;

import jakarta.validation.Valid;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(
            @Valid @RequestBody Register request
    ) {
        RegisterResponse response = userService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(
            @Valid @RequestBody LoginDto dto
    ) {
        String token = userService.login(dto);
        return ResponseEntity.ok(Map.of("token", token));
    }
}