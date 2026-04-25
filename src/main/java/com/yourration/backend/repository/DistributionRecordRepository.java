package com.yourration.backend.repository;

import com.yourration.backend.entity.DistributionRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DistributionRecordRepository extends JpaRepository<DistributionRecord, Long> {

    List<DistributionRecord> findByUserId(Long userId);
}
