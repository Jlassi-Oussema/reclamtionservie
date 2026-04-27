package com.transport.reclamationservice.client;

import com.transport.reclamationservice.dto.BookingDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.UUID;

@FeignClient(name = "booking-service", path = "/api/v1/bookings")
public interface BookingClient {

    @GetMapping("/{id}")
    BookingDTO getBooking(@PathVariable UUID id);
}