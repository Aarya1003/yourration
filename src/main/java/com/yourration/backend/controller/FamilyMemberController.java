package com.yourration.backend.controller;

import com.yourration.backend.dto.request.FamilyMemberRequest;
import com.yourration.backend.dto.response.ApiResponse;
import com.yourration.backend.service.FamilyMemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class FamilyMemberController {

    @Autowired
    private FamilyMemberService familyMemberService;

    // Admin adds a family member to a user
    @PostMapping("/users/{id}/family-members")
    public ResponseEntity<ApiResponse> addFamilyMember(@PathVariable Long id,
                                                       @RequestBody FamilyMemberRequest request) {
        Object result = familyMemberService.addFamilyMember(id, request);
        return ResponseEntity.ok(new ApiResponse(true, "Family member added", result));
    }

    // Admin fetches all family members of a user
    @GetMapping("/users/{id}/family-members")
    public ResponseEntity<ApiResponse> getFamilyMembers(@PathVariable Long id) {
        Object result = familyMemberService.getFamilyMembers(id);
        return ResponseEntity.ok(new ApiResponse(true, "Fetched successfully", result));
    }

    // Admin deletes a family member by id
    @DeleteMapping("/family-members/{id}")
    public ResponseEntity<ApiResponse> deleteFamilyMember(@PathVariable Long id) {
        familyMemberService.deleteFamilyMember(id);
        return ResponseEntity.ok(new ApiResponse(true, "Family member deleted", null));
    }
}
