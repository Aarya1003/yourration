package com.yourration.backend.dto.response;

import com.yourration.backend.enums.SlotStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SlotResponse {

    private Long id;
    private Long userId;
    private String userFullName;
    private String userPhoneNumber;
    private LocalDate slotDate;
    private String slotTime;
    private SlotStatus status;
}
