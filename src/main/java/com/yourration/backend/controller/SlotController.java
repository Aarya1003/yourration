package com.yourration.backend.controller;

import com.yourration.backend.dto.request.SlotGenerateRequest;
import com.yourration.backend.dto.request.SlotStatusUpdateRequest;
import com.yourration.backend.dto.response.ApiResponse;
import com.yourration.backend.entity.User;
import com.yourration.backend.service.SlotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
public class SlotController {

    @Autowired
    private SlotService slotService;

    // Admin generates slots for a list of users
    @PostMapping("/api/admin/slots/generate")
    public ResponseEntity<ApiResponse> generateSlots(@RequestBody SlotGenerateRequest request) {
        Object result = slotService.generateSlots(request);
        return ResponseEntity.ok(new ApiResponse(true, "Slots generated", result));
    }

    // Admin fetches all slots
    @GetMapping("/api/admin/slots")
    public ResponseEntity<ApiResponse> getAllSlots() {
        Object result = slotService.getAllSlots();
        return ResponseEntity.ok(new ApiResponse(true, "Fetched successfully", result));
    }

    // Logged in user fetches their assigned slot
    @GetMapping("/api/users/slot")
    public ResponseEntity<ApiResponse> getMySlot() {
        User current = (User) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();
        Object result = slotService.getMySlot(current);
        return ResponseEntity.ok(new ApiResponse(true, "Fetched successfully", result));
    }

    // Admin updates the status of a slot (COLLECTED or UNCLAIMED)
    @PutMapping("/api/admin/slots/{id}/status")
    public ResponseEntity<ApiResponse> updateStatus(@PathVariable Long id,
                                                    @RequestBody SlotStatusUpdateRequest request) {
        Object result = slotService.updateSlotStatus(id, request);
        return ResponseEntity.ok(new ApiResponse(true, "Slot status updated", result));
    }
}
