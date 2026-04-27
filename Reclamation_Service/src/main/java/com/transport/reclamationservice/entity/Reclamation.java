package com.transport.reclamationservice.entity;

import com.transport.reclamationservice.enums.ReclamationPriority;
import com.transport.reclamationservice.enums.ReclamationStatus;
import com.transport.reclamationservice.enums.ReclamationType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Reclamation {

    @Id
    @GeneratedValue
    private UUID id;

    private UUID userId;
    private UUID bookingId;

    private String title;

    @Column(length = 1000)
    private String description;

    @Enumerated(EnumType.STRING)
    private ReclamationType type;

    @Enumerated(EnumType.STRING)
    private ReclamationStatus status;

    @Enumerated(EnumType.STRING)
    private ReclamationPriority priority;

    private String imageUrl; // 🔥 NOUVEAU

    private LocalDateTime createdAt;
}