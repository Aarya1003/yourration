package com.yourration.backend.repository;

import com.yourration.backend.entity.VotingWindow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VotingWindowRepository extends JpaRepository<VotingWindow, Long> {

    Optional<VotingWindow> findByIsActiveTrue();
}
