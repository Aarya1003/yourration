package com.yourration.backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VotingResultResponse {

    private Long stockItemId;
    private String itemName;
    private Double totalRequestedQuantity;
    private Integer voterCount;
}
