package com.neobank360.service;

import com.neobank360.dto.LoginDto;
import com.neobank360.dto.Register;
import com.neobank360.dto.RegisterResponse;
import com.neobank360.entity.User;
import com.neobank360.repository.UserRepository;
import com.neobank360.config.JwtUtil;

import java.time.Year;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder;
    private final JwtUtil jwtUtil;
    private final Random random = new Random();

    public UserService(
            UserRepository userRepository,
            BCryptPasswordEncoder encoder,
            JwtUtil jwtUtil
    ) {
        this.userRepository = userRepository;
        this.encoder = encoder;
        this.jwtUtil = jwtUtil;
    }

    public RegisterResponse register(Register req) {

        if (userRepository.existsByEmail(req.getEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Email already exists"
            );
        }

        User user = new User();
        user.setFirstName(req.getFirstName());
        user.setLastName(req.getLastName());
        user.setGender(req.getGender());
        user.setEmail(req.getEmail());
        user.setAddress(req.getAddress());
        user.setAccountType(req.getAccountType());
        user.setMobileNumber(req.getMobileNumber());
        user.setPanNumber(req.getPanNumber());
        user.setAadharNumber(req.getAadharNumber());
        //user.setUsername(req.getEmail());                 // username = email
        user.setPassword(encoder.encode(req.getPassword()));
        user.setRole("USER");
        user.setAccountNumber(generateAccountNumber());

        User savedUser = userRepository.save(user);

        return new RegisterResponse(
                savedUser.getId(),
                savedUser.getFirstName() + " " + savedUser.getLastName(),
                savedUser.getEmail(),
                savedUser.getRole()
        );
    }

    public String login(LoginDto dto) {

        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.UNAUTHORIZED,
                                "User not found"
                        )
                );

        if (!encoder.matches(dto.getPassword(), user.getPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Invalid credentials"
            );
        }

        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getId());
        claims.put("role", user.getRole());
        claims.put("email", user.getEmail());
        claims.put("username", user.getUsername());
        claims.put("accountNumber", user.getAccountNumber());

        return jwtUtil.generateToken(claims, user.getEmail());
    }

    private String generateAccountNumber() {
        return "NB360-" +
                Year.now().getValue() + "-" +
                (10000000 + random.nextInt(90000000));
    }
}