package com.example.skillsprint.controller;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final Map<String, Account> accounts = new ConcurrentHashMap<>();

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody AuthRequest request) {
        String username = normalize(request.username());
        String password = normalize(request.password());

        if (username.isBlank() || password.isBlank()) {
            return ResponseEntity.badRequest()
                    .body(new AuthResponse(false, "Username and password are required", null));
        }

        if (password.length() < 6) {
            return ResponseEntity.badRequest()
                    .body(new AuthResponse(false, "Password must be at least 6 characters", null));
        }

        Account newAccount = new Account(username, password);
        Account existingAccount = accounts.putIfAbsent(username.toLowerCase(), newAccount);
        if (existingAccount != null) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(new AuthResponse(false, "Username already exists", null));
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new AuthResponse(true, "Registration successful", username));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        String username = normalize(request.username());
        String password = normalize(request.password());

        Account account = accounts.get(username.toLowerCase());
        if (account == null || !account.password().equals(password)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new AuthResponse(false, "Invalid username or password", null));
        }

        return ResponseEntity.ok(new AuthResponse(true, "Login successful", account.username()));
    }

    private String normalize(String value) {
        return value == null ? "" : value.trim();
    }

    public record AuthRequest(String username, String password) {
    }

    public record AuthResponse(boolean success, String message, String username) {
    }

    private record Account(String username, String password) {
    }
}
