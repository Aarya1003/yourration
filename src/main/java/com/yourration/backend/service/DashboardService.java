package com.yourration.backend.service;

import com.yourration.backend.dto.response.DashboardSummaryResponse;
import com.yourration.backend.entity.VotingWindow;
import com.yourration.backend.enums.DeliveryStatus;
import com.yourration.backend.enums.SlotStatus;
import com.yourration.backend.repository.DeliveryRequestRepository;
import com.yourration.backend.repository.SlotRepository;
import com.yourration.backend.repository.StockItemRepository;
import com.yourration.backend.repository.UserRepository;
import com.yourration.backend.repository.VotingWindowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private StockItemRepository stockItemRepository;

    @Autowired
    private StockService stockService;

    @Autowired
    private DeliveryRequestRepository deliveryRequestRepository;

    @Autowired
    private SlotRepository slotRepository;

    @Autowired
    private VotingWindowRepository votingWindowRepository;

    // Build and return dashboard summary information
    public DashboardSummaryResponse getSummary() {
        Long totalUsers = userRepository.count();
        Long totalStockItems = stockItemRepository.count();
        Long lowStockCount = (long) stockService.getLowStock().size();
        Long pendingDeliveries = deliveryRequestRepository.countByStatus(DeliveryStatus.REQUESTED);
        Long unclaimedRations = slotRepository.countByStatus(SlotStatus.UNCLAIMED);
        VotingWindow active = votingWindowRepository.findByIsActiveTrue().orElse(null);
        return new DashboardSummaryResponse(
                totalUsers, totalStockItems, lowStockCount,
                pendingDeliveries, unclaimedRations, active);
    }
}
