package com.yourration.backend.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

    private String fullName;
    private String phoneNumber;
    private String password;
    private String aadhaarNumber;
    private Boolean isElderly;
    private List<FamilyMemberRequest> familyMembers;
}
