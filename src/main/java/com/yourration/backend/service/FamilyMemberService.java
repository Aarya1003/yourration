package com.yourration.backend.service;

import com.yourration.backend.dto.request.FamilyMemberRequest;
import com.yourration.backend.dto.response.FamilyMemberResponse;
import com.yourration.backend.entity.FamilyMember;
import com.yourration.backend.entity.User;
import com.yourration.backend.repository.FamilyMemberRepository;
import com.yourration.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FamilyMemberService {

    @Autowired
    private FamilyMemberRepository familyMemberRepository;

    @Autowired
    private UserRepository userRepository;

    // Add a new family member to the given user
    public FamilyMemberResponse addFamilyMember(Long userId, FamilyMemberRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        FamilyMember fm = new FamilyMember();
        fm.setMemberName(request.getMemberName());
        fm.setRelation(request.getRelation());
        fm.setAadhaarNumber(request.getAadhaarNumber());
        fm.setUser(user);
        FamilyMember saved = familyMemberRepository.save(fm);
        return new FamilyMemberResponse(
                saved.getId(), saved.getMemberName(),
                saved.getRelation(), saved.getAadhaarNumber());
    }

    // Return all family members for a given user
    public List<FamilyMemberResponse> getFamilyMembers(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new RuntimeException("User not found");
        }
        List<FamilyMember> members = familyMemberRepository.findByUserId(userId);
        List<FamilyMemberResponse> responses = new ArrayList<>();
        for (FamilyMember m : members) {
            responses.add(new FamilyMemberResponse(
                    m.getId(), m.getMemberName(),
                    m.getRelation(), m.getAadhaarNumber()));
        }
        return responses;
    }

    // Delete a family member by their id
    public void deleteFamilyMember(Long id) {
        if (!familyMemberRepository.existsById(id)) {
            throw new RuntimeException("Family member not found");
        }
        familyMemberRepository.deleteById(id);
    }
}
