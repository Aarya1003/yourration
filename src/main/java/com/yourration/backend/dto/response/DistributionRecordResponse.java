package com.yourration.backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DistributionRecordResponse {

    private Long id;
    private Long userId;
    private String userFullName;
    private Long slotId;
    private String collectedByName;
    private String collectedByAadhaar;
    private String status;
    private LocalDateTime createdAt;
}
