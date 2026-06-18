package com.neobank.register;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldRegisterUserSuccessfully() throws Exception {

        String email = "user" + System.currentTimeMillis() + "@neobank.com";

        String json = """
        {
          "fullName": "JUnit User",
          "email": "%s",
          "password": "Strong@123"
        }
        """.formatted(email);

        mockMvc.perform(
                post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json)
        )
        .andExpect(status().isCreated());
    }

    @Test
    void shouldFailForDuplicateEmail() throws Exception {

        String email = "duplicate" + System.currentTimeMillis() + "@neobank.com";

        String json = """
        {
          "fullName": "Duplicate User",
          "email": "%s",
          "password": "Strong@123"
        }
        """.formatted(email);

        // First registration – OK
        mockMvc.perform(
                post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json)
        )
        .andExpect(status().isCreated());

        // Second registration – Conflict
        mockMvc.perform(
                post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json)
        )
        .andExpect(status().isConflict());
    }
    @Test
    void shouldFailForWeakPassword() throws Exception {

        String email = "weak" + System.currentTimeMillis() + "@neobank.com";

        String json = """
        {
          "fullName": "Weak Password User",
          "email": "%s",
          "password": "123456"
        }
        """.formatted(email);

        mockMvc.perform(
                post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json)
        )
        .andExpect(status().isBadRequest());
    }

    @Test
    void shouldLoginSuccessfullyAndReturnToken() throws Exception {

        String email = "login" + System.currentTimeMillis() + "@neobank.com";

        // Register user first
        String registerJson = """
        {
          "fullName": "Login User",
          "email": "%s",
          "password": "Strong@123"
        }
        """.formatted(email);

        mockMvc.perform(
                post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(registerJson)
        ).andExpect(status().isCreated());

        // Login
        String loginJson = """
        {
          "email": "%s",
          "password": "Strong@123"
        }
        """.formatted(email);

        mockMvc.perform(
                post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loginJson)
        )
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.token").exists());
    }

    // ✅ 5. Login with invalid password
    @Test
    void shouldFailLoginForInvalidPassword() throws Exception {

        String email = "wrongpass" + System.currentTimeMillis() + "@neobank.com";

        // Register user
        String registerJson = """
        {
          "fullName": "Wrong Password User",
          "email": "%s",
          "password": "Strong@123"
        }
        """.formatted(email);

        mockMvc.perform(
                post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(registerJson)
        ).andExpect(status().isCreated());

        // Login with wrong password
        String loginJson = """
        {
          "email": "%s",
          "password": "WrongPassword"
        }
        """.formatted(email);

        mockMvc.perform(
                post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loginJson)
        )
        .andExpect(status().isUnauthorized());
    }

    // ✅ 6. Login for non‑existing user
    @Test
    void shouldFailLoginForNonExistingUser() throws Exception {

        String loginJson = """
        {
          "email": "nouser@neobank.com",
          "password": "Strong@123"
        }
        """;

        mockMvc.perform(
                post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loginJson)
        )
        .andExpect(status().isUnauthorized());
    }
}