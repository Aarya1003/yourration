package com.yourration.backend.repository;

import com.yourration.backend.entity.Slot;
import com.yourration.backend.enums.SlotStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SlotRepository extends JpaRepository<Slot, Long> {

    Optional<Slot> findByUserId(Long userId);

    List<Slot> findByStatus(SlotStatus status);

    Long countByStatus(SlotStatus status);
}
