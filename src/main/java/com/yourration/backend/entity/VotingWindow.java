package com.yourration.backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "voting_windows")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VotingWindow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate startDate;

    private LocalDate endDate;

    private Boolean isActive = false;

    // Set default value for isActive when saving
    @PrePersist
    public void prePersist() {
        if (this.isActive == null) this.isActive = false;
    }
}
