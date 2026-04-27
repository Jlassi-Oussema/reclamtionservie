package com.transport.reclamationservice.dto;

import lombok.Data;

import java.util.UUID;
@Data
public class BookingDTO {

    private UUID id;
    private UUID userId;
    private UUID busId;
    private UUID routeId;

    // getters setters
}