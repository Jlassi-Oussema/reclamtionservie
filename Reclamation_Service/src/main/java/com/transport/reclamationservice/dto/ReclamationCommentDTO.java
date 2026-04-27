package com.transport.reclamationservice.dto;

import lombok.Data;
import java.util.UUID;

@Data
public class ReclamationCommentDTO {
    private UUID reclamationId;   // sur quelle réclamation
    private UUID userId;          // qui répond (admin ou user)
    private String message;       // le contenu
    private UUID parentCommentId; // null si réponse directe, sinon reply
}