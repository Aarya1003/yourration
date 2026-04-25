package com.yourration.backend.service;

import com.yourration.backend.dto.request.SlotGenerateRequest;
import com.yourration.backend.dto.request.SlotStatusUpdateRequest;
import com.yourration.backend.dto.response.SlotResponse;
import com.yourration.backend.entity.DistributionRecord;
import com.yourration.backend.entity.FamilyMember;
import com.yourration.backend.entity.Slot;
import com.yourration.backend.entity.User;
import com.yourration.backend.enums.SlotStatus;
import com.yourration.backend.repository.DistributionRecordRepository;
import com.yourration.backend.repository.FamilyMemberRepository;
import com.yourration.backend.repository.SlotRepository;
import com.yourration.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SlotService {

    @Autowired
    private SlotRepository slotRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DistributionRecordRepository distributionRecordRepository;

    @Autowired
    private FamilyMemberRepository familyMemberRepository;

    // Generate one slot for each user id in the list
    public List<SlotResponse> generateSlots(SlotGenerateRequest request) {
        if (request.getUserIds() == null || request.getUserIds().isEmpty()) {
            throw new RuntimeException("User ids list is empty");
        }
        List<SlotResponse> responses = new ArrayList<>();
        for (Long userId : request.getUserIds()) {
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found: " + userId));
            Slot slot = new Slot();
            slot.setUser(user);
            slot.setSlotDate(request.getSlotDate());
            slot.setSlotTime(request.getSlotTime());
            slot.setStatus(SlotStatus.ASSIGNED);
            Slot saved = slotRepository.save(slot);
            responses.add(toSlotResponse(saved));
        }
        return responses;
    }

    // Return all slots with user details
    public List<SlotResponse> getAllSlots() {
        List<Slot> slots = slotRepository.findAll();
        List<SlotResponse> responses = new ArrayList<>();
        for (Slot s : slots) {
            responses.add(toSlotResponse(s));
        }
        return responses;
    }

    // Return the logged in user's assigned slot
    public SlotResponse getMySlot(User currentUser) {
        Slot slot = slotRepository.findByUserId(currentUser.getId())
                .orElseThrow(() -> new RuntimeException("No slot assigned"));
        return toSlotResponse(slot);
    }

    // Update slot status, verify collector, create distribution record if collected
    public SlotResponse updateSlotStatus(Long id, SlotStatusUpdateRequest request) {
        Slot slot = slotRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Slot not found"));
        if (request.getStatus() == null) {
            throw new RuntimeException("Status is required");
        }
        // if marking as COLLECTED, verify the collector's aadhaar first
        if (request.getStatus() == SlotStatus.COLLECTED) {
            verifyCollector(slot.getUser(), request.getCollectedByAadhaar());
        }
        slot.setStatus(request.getStatus());
        Slot saved = slotRepository.save(slot);
        // if collected, create a distribution record
        if (request.getStatus() == SlotStatus.COLLECTED) {
            createDistributionRecord(saved, request);
        }
        return toSlotResponse(saved);
    }

    // Check that the collector's aadhaar matches the user or any family member
    private void verifyCollector(User slotOwner, String collectorAadhaar) {
        if (collectorAadhaar == null || collectorAadhaar.trim().isEmpty()) {
            throw new RuntimeException("Collector Aadhaar is required");
        }
        // check if it is the user's own aadhaar
        if (collectorAadhaar.equals(slotOwner.getAadhaarNumber())) {
            return;
        }
        // check if it matches any family member's aadhaar
        List<FamilyMember> members = familyMemberRepository.findByUserId(slotOwner.getId());
        for (FamilyMember m : members) {
            if (collectorAadhaar.equals(m.getAadhaarNumber())) {
                return;
            }
        }
        // no match found, reject
        throw new RuntimeException("Unauthorized collector: Aadhaar does not belong to this family");
    }

    // Helper to create a distribution record when ration is collected
    private void createDistributionRecord(Slot slot, SlotStatusUpdateRequest request) {
        DistributionRecord record = new DistributionRecord();
        record.setUser(slot.getUser());
        record.setSlot(slot);
        record.setCollectedByName(request.getCollectedByName());
        record.setCollectedByAadhaar(request.getCollectedByAadhaar());
        record.setStatus("COLLECTED");
        distributionRecordRepository.save(record);
    }

    // Helper to convert a Slot entity into a SlotResponse DTO
    private SlotResponse toSlotResponse(Slot slot) {
        User u = slot.getUser();
        return new SlotResponse(
                slot.getId(),
                u != null ? u.getId() : null,
                u != null ? u.getFullName() : null,
                u != null ? u.getPhoneNumber() : null,
                slot.getSlotDate(),
                slot.getSlotTime(),
                slot.getStatus());
    }
}