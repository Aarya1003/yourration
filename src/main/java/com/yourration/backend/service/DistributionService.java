package com.yourration.backend.service;

import com.yourration.backend.dto.response.DistributionRecordResponse;
import com.yourration.backend.entity.DistributionRecord;
import com.yourration.backend.entity.User;
import com.yourration.backend.repository.DistributionRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DistributionService {

    @Autowired
    private DistributionRecordRepository distributionRecordRepository;

    // Return all distribution records in the system
    public List<DistributionRecordResponse> getAllHistory() {
        List<DistributionRecord> records = distributionRecordRepository.findAll();
        return toResponses(records);
    }

    // Return distribution history for the logged in user
    public List<DistributionRecordResponse> getMyHistory(User currentUser) {
        List<DistributionRecord> records =
                distributionRecordRepository.findByUserId(currentUser.getId());
        return toResponses(records);
    }

    // Helper to convert a list of DistributionRecord to response DTOs
    private List<DistributionRecordResponse> toResponses(List<DistributionRecord> records) {
        List<DistributionRecordResponse> responses = new ArrayList<>();
        for (DistributionRecord r : records) {
            User u = r.getUser();
            responses.add(new DistributionRecordResponse(
                    r.getId(),
                    u != null ? u.getId() : null,
                    u != null ? u.getFullName() : null,
                    r.getSlot() != null ? r.getSlot().getId() : null,
                    r.getCollectedByName(),
                    r.getCollectedByAadhaar(),
                    r.getStatus(),
                    r.getCreatedAt()));
        }
        return responses;
    }
}
