package com.yourration.backend.controller;

import com.yourration.backend.dto.request.DeliveryRequestDto;
import com.yourration.backend.dto.request.DeliveryStatusUpdateRequest;
import com.yourration.backend.dto.response.ApiResponse;
import com.yourration.backend.entity.User;
import com.yourration.backend.service.DeliveryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
public class DeliveryController {

    @Autowired
    private DeliveryService deliveryService;

    // Elderly user requests home delivery
    @PostMapping("/api/users/delivery/request")
    public ResponseEntity<ApiResponse> createRequest(@RequestBody DeliveryRequestDto request) {
        User current = (User) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();
        Object result = deliveryService.createRequest(current, request);
        return ResponseEntity.ok(new ApiResponse(true, "Delivery requested", result));
    }

    // Admin fetches all delivery requests
    @GetMapping("/api/admin/delivery/requests")
    public ResponseEntity<ApiResponse> getAllRequests() {
        Object result = deliveryService.getAllRequests();
        return ResponseEntity.ok(new ApiResponse(true, "Fetched successfully", result));
    }

    // Admin updates the status of a delivery request
    @PutMapping("/api/admin/delivery/requests/{id}")
    public ResponseEntity<ApiResponse> updateStatus(@PathVariable Long id,
                                                    @RequestBody DeliveryStatusUpdateRequest request) {
        Object result = deliveryService.updateStatus(id, request);
        return ResponseEntity.ok(new ApiResponse(true, "Status updated", result));
    }

    // Logged in user fetches their own latest delivery request status
    @GetMapping("/api/users/delivery/status")
    public ResponseEntity<ApiResponse> getMyStatus() {
        User current = (User) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();
        Object result = deliveryService.getMyStatus(current);
        return ResponseEntity.ok(new ApiResponse(true, "Fetched successfully", result));
    }
}
