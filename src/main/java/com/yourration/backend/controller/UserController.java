package com.yourration.backend.controller;

import com.yourration.backend.dto.request.UpdateProfileRequest;
import com.yourration.backend.dto.request.UpdateUserRequest;
import com.yourration.backend.dto.response.ApiResponse;
import com.yourration.backend.entity.User;
import com.yourration.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    // Admin fetches all users with family members
    @GetMapping("/api/admin/users")
    public ResponseEntity<ApiResponse> getAllUsers() {
        Object result = userService.getAllUsers();
        return ResponseEntity.ok(new ApiResponse(true, "Fetched successfully", result));
    }

    // Admin fetches one user by id
    @GetMapping("/api/admin/users/{id}")
    public ResponseEntity<ApiResponse> getUserById(@PathVariable Long id) {
        Object result = userService.getUserById(id);
        return ResponseEntity.ok(new ApiResponse(true, "Fetched successfully", result));
    }

    // Admin updates user details
    @PutMapping("/api/admin/users/{id}")
    public ResponseEntity<ApiResponse> updateUser(@PathVariable Long id,
                                                  @RequestBody UpdateUserRequest request) {
        Object result = userService.updateUser(id, request);
        return ResponseEntity.ok(new ApiResponse(true, "Updated successfully", result));
    }

    // Admin soft deletes a user
    @DeleteMapping("/api/admin/users/{id}")
    public ResponseEntity<ApiResponse> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok(new ApiResponse(true, "Deleted successfully", null));
    }

    // Logged in user updates their own profile
    @PutMapping("/api/users/profile")
    public ResponseEntity<ApiResponse> updateProfile(@RequestBody UpdateProfileRequest request) {
        User current = (User) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();
        Object result = userService.updateProfile(current, request);
        return ResponseEntity.ok(new ApiResponse(true, "Profile updated", result));
    }
}
