package com.yourration.backend.repository;

import com.yourration.backend.entity.DeliveryRequest;
import com.yourration.backend.enums.DeliveryStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DeliveryRequestRepository extends JpaRepository<DeliveryRequest, Long> {

    Optional<DeliveryRequest> findTopByUserIdOrderByCreatedAtDesc(Long userId);

    Long countByStatus(DeliveryStatus status);
}
