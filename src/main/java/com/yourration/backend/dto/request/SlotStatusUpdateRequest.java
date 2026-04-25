package com.yourration.backend.dto.request;

import com.yourration.backend.enums.SlotStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SlotStatusUpdateRequest {

    private SlotStatus status;
    private String collectedByName;
    private String collectedByAadhaar;
}
