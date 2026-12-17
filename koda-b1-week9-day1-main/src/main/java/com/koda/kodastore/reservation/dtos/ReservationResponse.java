package com.koda.kodastore.reservation.dtos;

import java.time.Instant;

import com.koda.kodastore.reservation.models.ReservationStatus;
import com.koda.kodastore.reservation.models.StockReservation;

public record ReservationResponse(
        long id,
        long productId,
        int quantity,
        ReservationStatus status,
        Instant expiresAt) {
    public static ReservationResponse from(StockReservation row) {
        return new ReservationResponse(
                row.getId(), row.getProductId(),
                row.getQuantity(), row.getStatus(), row.getExpiresAt());
    }
}
