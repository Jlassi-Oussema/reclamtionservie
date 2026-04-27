package com.transport.reclamationservice.controller;

import com.transport.reclamationservice.dto.ReclamationDTO;
import com.transport.reclamationservice.dto.ReclamationResponseDTO;
import com.transport.reclamationservice.enums.ReclamationStatus;
import com.transport.reclamationservice.service.ReclamationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/reclamation")
@RequiredArgsConstructor
public class ReclamationController {

    private final ReclamationService service;

    // ✅ CREATE
    @PostMapping
    public ReclamationResponseDTO create(@RequestBody ReclamationDTO dto) {
        return service.create(dto);
    }

    // ✅ GET ALL
    @GetMapping
    public List<ReclamationResponseDTO> getAll() {
        return service.getAll();
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public ReclamationResponseDTO getById(@PathVariable UUID id) {
        return service.getById(id);
    }

    // ✅ GET BY USER
    @GetMapping("/user/{userId}")
    public List<ReclamationResponseDTO> getByUser(@PathVariable UUID userId) {
        return service.getByUser(userId);
    }

    // 🔄 UPDATE STATUS
    @PutMapping("/{id}/status")
    public ReclamationResponseDTO updateStatus(
            @PathVariable UUID id,
            @RequestParam ReclamationStatus status) {

        return service.updateStatus(id, status);
    }
    @PostMapping("/{id}/image")
    public ReclamationResponseDTO uploadImage(
            @PathVariable UUID id,
            @RequestParam("file") MultipartFile file) {
        return service.uploadImage(id, file);
    }

    // ❌ DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}