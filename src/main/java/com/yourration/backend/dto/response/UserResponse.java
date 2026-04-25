package com.yourration.backend.dto.response;

import com.yourration.backend.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

    private Long id;
    private String fullName;
    private String phoneNumber;
    private String aadhaarNumber;
    private Role role;
    private Boolean isElderly;
    private Boolean isActive;
    private List<FamilyMemberResponse> familyMembers;
}
