package com.yourration.backend.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FamilyMemberRequest {

    private String memberName;
    private String relation;
    private String aadhaarNumber;
}
