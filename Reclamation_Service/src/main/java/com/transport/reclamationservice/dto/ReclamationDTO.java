package com.transport.reclamationservice.dto;

import com.transport.reclamationservice.enums.ReclamationPriority;
import com.transport.reclamationservice.enums.ReclamationType;
import lombok.Data;
import java.util.UUID;

@Data
public class ReclamationDTO {
    private UUID userId;
    private UUID bookingId;      // optionnel pour l'instant
    private String title;
    private String description;
    private ReclamationType type;
    private ReclamationPriority priority;  // ✅ ajouté
}