package com.yourration.backend.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SlotGenerateRequest {

    private LocalDate slotDate;
    private String slotTime;
    private List<Long> userIds;
}
