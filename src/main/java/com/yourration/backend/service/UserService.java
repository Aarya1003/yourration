package com.yourration.backend.service;

import com.yourration.backend.dto.request.UpdateProfileRequest;
import com.yourration.backend.dto.request.UpdateUserRequest;
import com.yourration.backend.dto.response.UserResponse;
import com.yourration.backend.entity.FamilyMember;
import com.yourration.backend.entity.User;
import com.yourration.backend.repository.FamilyMemberRepository;
import com.yourration.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FamilyMemberRepository familyMemberRepository;

    @Autowired
    private AuthService authService;

    // Return all users along with their family members
    public List<UserResponse> getAllUsers() {
        List<User> users = userRepository.findAll();
        List<UserResponse> responses = new ArrayList<>();
        for (User u : users) {
            List<FamilyMember> members = familyMemberRepository.findByUserId(u.getId());
            responses.add(authService.toUserResponse(u, members));
        }
        return responses;
    }

    // Return one user with their family members
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        List<FamilyMember> members = familyMemberRepository.findByUserId(id);
        return authService.toUserResponse(user, members);
    }

    // Update details of a user by admin
    public UserResponse updateUser(Long id, UpdateUserRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        if (request.getFullName() != null) user.setFullName(request.getFullName());
        if (request.getIsElderly() != null) user.setIsElderly(request.getIsElderly());
        User saved = userRepository.save(user);
        List<FamilyMember> members = familyMemberRepository.findByUserId(id);
        return authService.toUserResponse(saved, members);
    }

    // Soft delete a user by setting isActive to false
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setIsActive(false);
        userRepository.save(user);
    }

    // Logged in user updates their own name and phone number
    public UserResponse updateProfile(User currentUser, UpdateProfileRequest request) {
        if (request.getFullName() != null) {
            currentUser.setFullName(request.getFullName());
        }
        if (request.getPhoneNumber() != null
                && !request.getPhoneNumber().equals(currentUser.getPhoneNumber())) {
            if (userRepository.existsByPhoneNumber(request.getPhoneNumber())) {
                throw new RuntimeException("Phone number already in use");
            }
            currentUser.setPhoneNumber(request.getPhoneNumber());
        }
        User saved = userRepository.save(currentUser);
        List<FamilyMember> members = familyMemberRepository.findByUserId(saved.getId());
        return authService.toUserResponse(saved, members);
    }
}
