package com.transport.reclamationservice.repository;

import com.transport.reclamationservice.entity.Reclamation;
import com.transport.reclamationservice.enums.ReclamationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ReclamationRepository extends JpaRepository<Reclamation, UUID> {

    // 🔍 récupérer toutes les réclamations d’un user
    List<Reclamation> findByUserId(UUID userId);

    // 🔍 filtrer par status
    List<Reclamation> findByStatus(ReclamationStatus status);

    // 🔍 filtrer par booking
    List<Reclamation> findByBookingId(UUID bookingId);
}