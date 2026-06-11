package com.capstone.ebookstore.controller;

import com.capstone.ebookstore.dto.auth.AuthResponse;
import com.capstone.ebookstore.dto.auth.LoginRequest;
import com.capstone.ebookstore.dto.auth.RegisterRequest;
import com.capstone.ebookstore.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(
        origins = "http://localhost:4200"
)
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse>
    register(
            @Valid
            @RequestBody
            RegisterRequest request) {

        return ResponseEntity.ok(
                authService.register(
                        request
                )
        );
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse>
    login(
            @Valid
            @RequestBody
            LoginRequest request) {

        return ResponseEntity.ok(
                authService.login(
                        request
                )
        );
    }
}