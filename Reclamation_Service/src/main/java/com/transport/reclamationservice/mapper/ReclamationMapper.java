package com.transport.reclamationservice.mapper;

import com.transport.reclamationservice.dto.ReclamationDTO;
import com.transport.reclamationservice.dto.ReclamationResponseDTO;
import com.transport.reclamationservice.entity.Reclamation;
import org.springframework.stereotype.Component;

@Component
public class ReclamationMapper {

    // 🔹 DTO → ENTITY
    public Reclamation toEntity(ReclamationDTO dto) {

        Reclamation r = new Reclamation();

        r.setUserId(dto.getUserId());
        r.setBookingId(dto.getBookingId());
        r.setTitle(dto.getTitle());
        r.setDescription(dto.getDescription());
        r.setType(dto.getType());

        return r;
    }

    // 🔹 ENTITY → DTO (response)
    public ReclamationResponseDTO toDTO(Reclamation r) {

        ReclamationResponseDTO dto = new ReclamationResponseDTO();

        dto.setId(r.getId());
        dto.setTitle(r.getTitle());
        dto.setDescription(r.getDescription());
        dto.setType(r.getType());
        dto.setStatus(r.getStatus());
        dto.setPriority(r.getPriority());
        dto.setImageUrl(r.getImageUrl());
        dto.setCreatedAt(r.getCreatedAt());

        return dto;
    }
}