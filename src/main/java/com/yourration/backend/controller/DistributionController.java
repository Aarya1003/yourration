package com.yourration.backend.controller;

import com.yourration.backend.dto.response.ApiResponse;
import com.yourration.backend.entity.User;
import com.yourration.backend.service.DistributionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
public class DistributionController {

    @Autowired
    private DistributionService distributionService;

    // Admin fetches all distribution records
    @GetMapping("/api/admin/distribution/history")
    public ResponseEntity<ApiResponse> getAllHistory() {
        Object result = distributionService.getAllHistory();
        return ResponseEntity.ok(new ApiResponse(true, "Fetched successfully", result));
    }

    // Logged in user fetches their own collection history
    @GetMapping("/api/users/distribution/history")
    public ResponseEntity<ApiResponse> getMyHistory() {
        User current = (User) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();
        Object result = distributionService.getMyHistory(current);
        return ResponseEntity.ok(new ApiResponse(true, "Fetched successfully", result));
    }
}
