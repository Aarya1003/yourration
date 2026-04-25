package com.yourration.backend.controller;

import com.yourration.backend.dto.request.LoginRequest;
import com.yourration.backend.dto.request.RegisterRequest;
import com.yourration.backend.dto.response.ApiResponse;
import com.yourration.backend.entity.User;
import com.yourration.backend.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    // Register a new family into the system
    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@RequestBody RegisterRequest request) {
        Object result = authService.register(request);
        return ResponseEntity.ok(new ApiResponse(true, "Registered successfully", result));
    }

    // Authenticate user and return JWT token
    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(@RequestBody LoginRequest request) {
        Object result = authService.login(request);
        return ResponseEntity.ok(new ApiResponse(true, "Login successful", result));
    }

    // Return currently logged in user's details and family members
    @GetMapping("/me")
    public ResponseEntity<ApiResponse> me() {
        User current = (User) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();
        Object result = authService.getCurrentUser(current);
        return ResponseEntity.ok(new ApiResponse(true, "Fetched successfully", result));
    }
}
