package com.koda.kodastore.reservation.exception;

public class ReservationConflicException extends RuntimeException {
    public ReservationConflicException() {
        super("Stock yang tersedia tidak mencukupi");
    }
}
