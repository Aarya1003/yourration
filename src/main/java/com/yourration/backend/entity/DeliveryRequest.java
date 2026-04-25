package com.yourration.backend.entity;

import com.yourration.backend.enums.DeliveryStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "delivery_requests")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    private String deliveryAddress;

    @Enumerated(EnumType.STRING)
    private DeliveryStatus status = DeliveryStatus.REQUESTED;

    private LocalDateTime createdAt;

    // Automatically set created time and default status
    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        if (this.status == null) this.status = DeliveryStatus.REQUESTED;
    }
}
