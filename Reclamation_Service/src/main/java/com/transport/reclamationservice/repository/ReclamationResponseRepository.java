package com.transport.reclamationservice.repository;

import com.transport.reclamationservice.entity.ReclamationResponse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ReclamationResponseRepository extends JpaRepository<ReclamationResponse, UUID> {

    // commentaires d'une réclamation
    List<ReclamationResponse> findByReclamationId(UUID reclamationId);

    // réponses d'un commentaire
    List<ReclamationResponse> findByParentCommentId(UUID parentId);

    // commentaires d'un user
    List<ReclamationResponse> findByUserId(UUID userId);
}