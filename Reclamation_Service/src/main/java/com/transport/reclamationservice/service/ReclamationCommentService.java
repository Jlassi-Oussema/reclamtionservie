package com.transport.reclamationservice.service;

import com.transport.reclamationservice.dto.ReclamationCommentDTO;
import com.transport.reclamationservice.dto.ReclamationCommentResponseDTO;
import com.transport.reclamationservice.entity.ReclamationResponse;
import com.transport.reclamationservice.repository.ReclamationResponseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ReclamationCommentService {

    private final ReclamationResponseRepository repo;

    public ReclamationCommentResponseDTO create(ReclamationCommentDTO dto) {
        ReclamationResponse c = new ReclamationResponse();
        c.setReclamationId(dto.getReclamationId());
        c.setUserId(dto.getUserId());
        c.setMessage(dto.getMessage());
        c.setParentCommentId(dto.getParentCommentId());
        c.setCreatedAt(LocalDateTime.now());
        return toDTO(repo.save(c));
    }

    public List<ReclamationCommentResponseDTO> getByReclamation(UUID reclamationId) {
        return repo.findByReclamationId(reclamationId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public List<ReclamationCommentResponseDTO> getReplies(UUID parentId) {
        return repo.findByParentCommentId(parentId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public ReclamationCommentResponseDTO update(UUID id, ReclamationCommentDTO dto) {
        ReclamationResponse c = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Comment not found"));
        c.setMessage(dto.getMessage());
        return toDTO(repo.save(c));
    }

    public void delete(UUID id) {
        repo.deleteById(id);
    }

    private ReclamationCommentResponseDTO toDTO(ReclamationResponse c) {
        ReclamationCommentResponseDTO dto = new ReclamationCommentResponseDTO();
        dto.setId(c.getId());
        dto.setReclamationId(c.getReclamationId());
        dto.setUserId(c.getUserId());
        dto.setMessage(c.getMessage());
        dto.setParentCommentId(c.getParentCommentId());
        dto.setCreatedAt(c.getCreatedAt());
        return dto;
    }
}