package com.transport.reclamationservice.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class ReclamationCommentResponseDTO {
    private UUID id;
    private UUID reclamationId;
    private UUID userId;
    private String message;
    private UUID parentCommentId;
    private LocalDateTime createdAt;
}