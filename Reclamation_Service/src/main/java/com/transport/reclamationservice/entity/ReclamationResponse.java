package com.transport.reclamationservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReclamationResponse {

    @Id
    @GeneratedValue
    private UUID id;

    private UUID reclamationId;

    private UUID userId;

    @Column(length = 1000)
    private String message;

    private LocalDateTime createdAt;

    private UUID parentCommentId;; // pour réponses
}