package com.yourration.backend.service;

import com.yourration.backend.config.JwtUtil;
import com.yourration.backend.dto.request.FamilyMemberRequest;
import com.yourration.backend.dto.request.LoginRequest;
import com.yourration.backend.dto.request.RegisterRequest;
import com.yourration.backend.dto.response.FamilyMemberResponse;
import com.yourration.backend.dto.response.LoginResponse;
import com.yourration.backend.dto.response.RegisterResponse;
import com.yourration.backend.dto.response.UserResponse;
import com.yourration.backend.entity.FamilyMember;
import com.yourration.backend.entity.User;
import com.yourration.backend.enums.Role;
import com.yourration.backend.repository.FamilyMemberRepository;
import com.yourration.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FamilyMemberRepository familyMemberRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    // Register a new family, first user becomes ADMIN, rest are USER
    public RegisterResponse register(RegisterRequest request) {
        // check duplicate phone and aadhaar
        if (userRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new RuntimeException("Phone number already registered");
        }
        if (userRepository.existsByAadhaarNumber(request.getAadhaarNumber())) {
            throw new RuntimeException("Aadhaar number already registered");
        }
        // build user and set role
        User user = new User();
        user.setFullName(request.getFullName());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setAadhaarNumber(request.getAadhaarNumber());
        user.setIsElderly(request.getIsElderly() != null && request.getIsElderly());
        user.setRole(userRepository.count() == 0 ? Role.ADMIN : Role.USER);
        User saved = userRepository.save(user);
        // save family members if any
        saveFamilyMembers(saved, request.getFamilyMembers());
        return new RegisterResponse(saved.getId(), saved.getFullName(), saved.getPhoneNumber());
    }

    // Save each family member linked to the given user
    private void saveFamilyMembers(User user, List<FamilyMemberRequest> members) {
        if (members == null || members.isEmpty()) return;
        for (FamilyMemberRequest m : members) {
            FamilyMember fm = new FamilyMember();
            fm.setMemberName(m.getMemberName());
            fm.setRelation(m.getRelation());
            fm.setAadhaarNumber(m.getAadhaarNumber());
            fm.setUser(user);
            familyMemberRepository.save(fm);
        }
    }

    // Authenticate a user and return a JWT token
    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByPhoneNumber(request.getPhoneNumber())
                .orElseThrow(() -> new RuntimeException("Invalid phone number or password"));
        if (!user.getIsActive()) {
            throw new RuntimeException("User account is deactivated");
        }
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid phone number or password");
        }
        String token = jwtUtil.generateToken(user.getPhoneNumber());
        return new LoginResponse(token, user.getRole(), user.getFullName());
    }

    // Return currently logged in user along with family members
    public UserResponse getCurrentUser(User currentUser) {
        List<FamilyMember> members = familyMemberRepository.findByUserId(currentUser.getId());
        return toUserResponse(currentUser, members);
    }

    // Helper to build a UserResponse from a User and its members
    public UserResponse toUserResponse(User user, List<FamilyMember> members) {
        List<FamilyMemberResponse> memberResponses = new ArrayList<>();
        if (members != null) {
            for (FamilyMember m : members) {
                memberResponses.add(new FamilyMemberResponse(
                        m.getId(), m.getMemberName(), m.getRelation(), m.getAadhaarNumber()));
            }
        }
        return new UserResponse(
                user.getId(), user.getFullName(), user.getPhoneNumber(),
                user.getAadhaarNumber(), user.getRole(), user.getIsElderly(),
                user.getIsActive(), memberResponses);
    }
}
