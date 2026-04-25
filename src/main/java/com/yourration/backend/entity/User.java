package com.yourration.backend.entity;

import com.yourration.backend.enums.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;

    @Column(unique = true)
    private String phoneNumber;

    private String password;

    @Column(unique = true)
    private String aadhaarNumber;

    @Enumerated(EnumType.STRING)
    private Role role;

    private Boolean isElderly = false;

    private Boolean isActive = true;

    private LocalDateTime createdAt;

    // Automatically set the creation time before saving
    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        if (this.isElderly == null) this.isElderly = false;
        if (this.isActive == null) this.isActive = true;
    }
}
