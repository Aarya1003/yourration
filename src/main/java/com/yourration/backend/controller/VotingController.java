package com.yourration.backend.controller;

import com.yourration.backend.dto.request.VoteRequest;
import com.yourration.backend.dto.request.VotingWindowRequest;
import com.yourration.backend.dto.response.ApiResponse;
import com.yourration.backend.entity.User;
import com.yourration.backend.service.VotingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
public class VotingController {

    @Autowired
    private VotingService votingService;

    // Admin creates a voting window
    @PostMapping("/api/admin/voting/window")
    public ResponseEntity<ApiResponse> createWindow(@RequestBody VotingWindowRequest request) {
        Object result = votingService.createVotingWindow(request);
        return ResponseEntity.ok(new ApiResponse(true, "Voting window opened", result));
    }

    // Admin closes an existing voting window
    @PutMapping("/api/admin/voting/window/{id}/close")
    public ResponseEntity<ApiResponse> closeWindow(@PathVariable Long id) {
        Object result = votingService.closeVotingWindow(id);
        return ResponseEntity.ok(new ApiResponse(true, "Voting window closed", result));
    }

    // Both USER and ADMIN can see the currently active voting window
    @GetMapping("/api/voting/window")
    public ResponseEntity<ApiResponse> getActiveWindow() {
        Object result = votingService.getActiveWindow();
        return ResponseEntity.ok(new ApiResponse(true, "Fetched successfully", result));
    }

    // User casts a vote for an item in the active window
    @PostMapping("/api/users/vote")
    public ResponseEntity<ApiResponse> castVote(@RequestBody VoteRequest request) {
        User current = (User) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();
        Object result = votingService.castVote(current, request);
        return ResponseEntity.ok(new ApiResponse(true, "Vote recorded", result));
    }

    // Admin views voting results grouped per item
    @GetMapping("/api/admin/voting/results")
    public ResponseEntity<ApiResponse> getResults() {
        Object result = votingService.getVotingResults();
        return ResponseEntity.ok(new ApiResponse(true, "Fetched successfully", result));
    }
}
