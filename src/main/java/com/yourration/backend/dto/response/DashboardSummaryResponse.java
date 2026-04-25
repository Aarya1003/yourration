package com.yourration.backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardSummaryResponse {

    private Long totalUsers;
    private Long totalStockItems;
    private Long lowStockCount;
    private Long pendingDeliveries;
    private Long unclaimedRations;
    private Object activeVotingWindow;
}
