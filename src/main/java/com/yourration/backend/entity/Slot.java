package com.yourration.backend.entity;

import com.yourration.backend.enums.SlotStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "slots")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Slot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    private LocalDate slotDate;

    private String slotTime;

    @Enumerated(EnumType.STRING)
    private SlotStatus status = SlotStatus.ASSIGNED;

    // Set default status if not provided
    @PrePersist
    public void prePersist() {
        if (this.status == null) this.status = SlotStatus.ASSIGNED;
    }
}
