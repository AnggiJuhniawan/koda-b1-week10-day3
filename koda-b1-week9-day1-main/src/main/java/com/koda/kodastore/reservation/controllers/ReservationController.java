package com.koda.kodastore.reservation.controllers;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.koda.kodastore.reservation.dtos.ReservationResponse;
import com.koda.kodastore.reservation.dtos.ReserveStockRequest;
import com.koda.kodastore.reservation.services.ReservationService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/reservations")
@RequiredArgsConstructor
public class ReservationController {
    private final ReservationService service;

    @PostMapping
    public ResponseEntity<ReservationResponse> reserve(@Valid @RequestBody ReserveStockRequest body) {
        var result = service.reserve(body);
        URI location = URI.create("/api/v1/reservations/" + result.id());
        return ResponseEntity.created(location).body(result);
    }

    @GetMapping("/{id}")
    public ReservationResponse findMine(
            @PathVariable("id") @Positive long id) {
        return service.findMine(id);
    }

}
