package com.yourration.backend.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VotingWindowRequest {

    private LocalDate startDate;
    private LocalDate endDate;
}
