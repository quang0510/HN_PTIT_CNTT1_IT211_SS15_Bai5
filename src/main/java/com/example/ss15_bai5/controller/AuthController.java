package com.example.ss15_bai5.controller;

import com.example.ss15_bai5.dto.AuthRequest;
import com.example.ss15_bai5.dto.AuthResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private static Map<String, String> userDatabase = new HashMap<>();

    @Autowired
    private PasswordEncoder passwordEncoder;

    // 1. API Đăng ký
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody AuthRequest request) {
        if (userDatabase.containsKey(request.getUsername())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(new AuthResponse("Username already exists!"));
        }

        String encodedPassword = passwordEncoder.encode(request.getPassword());
        userDatabase.put(request.getUsername(), encodedPassword);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new AuthResponse("User registered successfully!"));
    }

    // 2. API Đăng nhập
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        String storedPassword = userDatabase.get(request.getUsername());

        if (storedPassword != null && passwordEncoder.matches(request.getPassword(), storedPassword)) {
            return ResponseEntity.ok(new AuthResponse("Login successful!"));
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(new AuthResponse("Invalid username or password!"));
    }
}