package com.transport.reclamationservice.controller;

import com.transport.reclamationservice.dto.ReclamationCommentDTO;
import com.transport.reclamationservice.dto.ReclamationCommentResponseDTO;
import com.transport.reclamationservice.service.ReclamationCommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/reclamation/comments")
@RequiredArgsConstructor
public class ReclamationCommentController {

    private final ReclamationCommentService service;

    // Admin ou user répond à une réclamation
    @PostMapping
    public ReclamationCommentResponseDTO create(
            @RequestBody ReclamationCommentDTO dto) {
        return service.create(dto);
    }

    // Tous les commentaires d'une réclamation
    @GetMapping("/reclamation/{reclamationId}")
    public List<ReclamationCommentResponseDTO> getByReclamation(
            @PathVariable UUID reclamationId) {
        return service.getByReclamation(reclamationId);
    }

    // Replies d'un commentaire
    @GetMapping("/replies/{parentId}")
    public List<ReclamationCommentResponseDTO> getReplies(
            @PathVariable UUID parentId) {
        return service.getReplies(parentId);
    }

    // Modifier un commentaire
    @PutMapping("/{id}")
    public ReclamationCommentResponseDTO update(
            @PathVariable UUID id,
            @RequestBody ReclamationCommentDTO dto) {
        return service.update(id, dto);
    }

    // Supprimer
    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}