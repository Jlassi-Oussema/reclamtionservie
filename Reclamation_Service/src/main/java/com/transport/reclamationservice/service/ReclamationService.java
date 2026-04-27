package com.transport.reclamationservice.service;

import com.transport.reclamationservice.client.BookingClient;
import com.transport.reclamationservice.dto.BookingDTO;
import com.transport.reclamationservice.dto.ReclamationDTO;
import com.transport.reclamationservice.dto.ReclamationResponseDTO;
import com.transport.reclamationservice.entity.Reclamation;
import com.transport.reclamationservice.enums.ReclamationPriority;
import com.transport.reclamationservice.enums.ReclamationStatus;
import com.transport.reclamationservice.enums.ReclamationType;
import com.transport.reclamationservice.mapper.ReclamationMapper;
import com.transport.reclamationservice.repository.ReclamationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ReclamationService {

    private final ReclamationRepository repository;
    private final ReclamationMapper mapper;
    private final BookingClient bookingClient;


    public  ReclamationResponseDTO create(ReclamationDTO dto) {

        Reclamation r = mapper.toEntity(dto);

        // ✅ Ne pas appeler Feign si bookingId est null
        if (dto.getBookingId() != null) {
            try {
                BookingDTO booking = bookingClient.getBooking(dto.getBookingId());
                if (booking != null) {
                    r.setUserId(booking.getUserId());
                    r.setBookingId(booking.getId());
                }
            } catch (Exception e) {
                // booking introuvable ou service down — on continue quand même
            }
        }

        // ✅ userId depuis le DTO (envoyé par Angular via JWT)
        if (r.getUserId() == null && dto.getUserId() != null) {
            r.setUserId(dto.getUserId());
        }

        r.setPriority(determinePriority(dto.getType()));
        r.setStatus(ReclamationStatus.OPEN);
        r.setCreatedAt(LocalDateTime.now());

        return mapper.toDTO(repository.save(r));
    }

    // ✅ GET ALL
    public List<ReclamationResponseDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    // ✅ GET BY ID
    public ReclamationResponseDTO getById(UUID id) {
        Reclamation r = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reclamation not found"));

        return mapper.toDTO(r);
    }

    // ✅ GET BY USER
    public List<ReclamationResponseDTO> getByUser(UUID userId) {
        return repository.findByUserId(userId)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    // 🔄 UPDATE STATUS
    public ReclamationResponseDTO updateStatus(UUID id, ReclamationStatus status) {
        Reclamation r = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reclamation not found"));

        r.setStatus(status);

        return mapper.toDTO(repository.save(r));
    }
    public ReclamationResponseDTO uploadImage(UUID id, MultipartFile file) {
        Reclamation r = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reclamation not found"));

        try {
            // Créer dossier uploads s'il n'existe pas
            String uploadDir = "uploads/reclamations/";
            java.nio.file.Path uploadPath = java.nio.file.Paths.get(uploadDir);
            if (!java.nio.file.Files.exists(uploadPath)) {
                java.nio.file.Files.createDirectories(uploadPath);
            }

            // Nom unique pour éviter les conflits
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
            java.nio.file.Path filePath = uploadPath.resolve(fileName);
            java.nio.file.Files.copy(
                    file.getInputStream(),
                    filePath,
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING
            );

            // Sauvegarder l'URL dans la réclamation
            r.setImageUrl("/uploads/reclamations/" + fileName);
            return mapper.toDTO(repository.save(r));

        } catch (Exception e) {
            throw new RuntimeException("Failed to upload image: " + e.getMessage());
        }
    }

    // ❌ DELETE
    public void delete(UUID id) {
        repository.deleteById(id);
    }

    private ReclamationPriority determinePriority(ReclamationType type) {

        if (type == null) {
            return ReclamationPriority.MEDIUM;
        }

        switch (type) {
            case DELAY:
                return ReclamationPriority.HIGH;

            case TECHNICAL_PROBLEM:
                return ReclamationPriority.URGENT;

            case STAFF_BEHAVIOR:
                return ReclamationPriority.MEDIUM;

            case SEAT_ISSUE:
                return ReclamationPriority.MEDIUM;

            case CLEANLINESS:
                return ReclamationPriority.LOW;

            case PAYMENT:
                return ReclamationPriority.HIGH;

            default:
                return ReclamationPriority.MEDIUM;
        }
    }
}