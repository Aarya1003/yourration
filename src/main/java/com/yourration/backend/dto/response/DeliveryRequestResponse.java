package com.yourration.backend.dto.response;

import com.yourration.backend.enums.DeliveryStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryRequestResponse {

    private Long id;
    private Long userId;
    private String userFullName;
    private String userPhoneNumber;
    private String deliveryAddress;
    private DeliveryStatus status;
    private LocalDateTime createdAt;
}
