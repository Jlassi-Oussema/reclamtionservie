package com.transport.reclamationservice.dto;

import com.transport.reclamationservice.enums.ReclamationPriority;
import com.transport.reclamationservice.enums.ReclamationStatus;
import com.transport.reclamationservice.enums.ReclamationType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class ReclamationResponseDTO {

    private UUID id;

    private String title;
    private String description;
    @Enumerated(EnumType.STRING)

    private ReclamationType type;
    @Enumerated(EnumType.STRING)

    private ReclamationStatus status;
    @Enumerated(EnumType.STRING)

    private ReclamationPriority priority;

    private String imageUrl;

    private LocalDateTime createdAt;
}