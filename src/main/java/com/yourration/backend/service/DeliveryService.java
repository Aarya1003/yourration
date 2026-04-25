package com.yourration.backend.service;

import com.yourration.backend.dto.request.DeliveryRequestDto;
import com.yourration.backend.dto.request.DeliveryStatusUpdateRequest;
import com.yourration.backend.dto.response.DeliveryRequestResponse;
import com.yourration.backend.entity.DeliveryRequest;
import com.yourration.backend.entity.User;
import com.yourration.backend.enums.DeliveryStatus;
import com.yourration.backend.repository.DeliveryRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DeliveryService {

    @Autowired
    private DeliveryRequestRepository deliveryRequestRepository;

    // Create a delivery request for an elderly user only
    public DeliveryRequestResponse createRequest(User currentUser, DeliveryRequestDto request) {
        if (currentUser.getIsElderly() == null || !currentUser.getIsElderly()) {
            throw new RuntimeException("Only elderly users can request delivery");
        }
        DeliveryRequest dr = new DeliveryRequest();
        dr.setUser(currentUser);
        dr.setDeliveryAddress(request.getDeliveryAddress());
        dr.setStatus(DeliveryStatus.REQUESTED);
        DeliveryRequest saved = deliveryRequestRepository.save(dr);
        return toResponse(saved);
    }

    // Return all delivery requests with user details
    public List<DeliveryRequestResponse> getAllRequests() {
        List<DeliveryRequest> all = deliveryRequestRepository.findAll();
        List<DeliveryRequestResponse> responses = new ArrayList<>();
        for (DeliveryRequest r : all) {
            responses.add(toResponse(r));
        }
        return responses;
    }

    // Update the status of a delivery request
    public DeliveryRequestResponse updateStatus(Long id, DeliveryStatusUpdateRequest request) {
        DeliveryRequest dr = deliveryRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Delivery request not found"));
        if (request.getStatus() == null) {
            throw new RuntimeException("Status is required");
        }
        dr.setStatus(request.getStatus());
        return toResponse(deliveryRequestRepository.save(dr));
    }

    // Return the logged in user's latest delivery request
    public DeliveryRequestResponse getMyStatus(User currentUser) {
        DeliveryRequest dr = deliveryRequestRepository
                .findTopByUserIdOrderByCreatedAtDesc(currentUser.getId())
                .orElseThrow(() -> new RuntimeException("No delivery request found"));
        return toResponse(dr);
    }

    // Helper to convert a DeliveryRequest to a response DTO
    private DeliveryRequestResponse toResponse(DeliveryRequest dr) {
        User u = dr.getUser();
        return new DeliveryRequestResponse(
                dr.getId(),
                u != null ? u.getId() : null,
                u != null ? u.getFullName() : null,
                u != null ? u.getPhoneNumber() : null,
                dr.getDeliveryAddress(),
                dr.getStatus(),
                dr.getCreatedAt());
    }
}
