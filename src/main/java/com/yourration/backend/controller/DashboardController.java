package com.yourration.backend.controller;

import com.yourration.backend.dto.response.ApiResponse;
import com.yourration.backend.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    // Admin views dashboard summary counts and active voting window
    @GetMapping("/summary")
    public ResponseEntity<ApiResponse> getSummary() {
        Object result = dashboardService.getSummary();
        return ResponseEntity.ok(new ApiResponse(true, "Fetched successfully", result));
    }
}
