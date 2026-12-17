package com.koda.kodastore.reservation.exception;

public class ReservationNotFoundException extends RuntimeException {
    public ReservationNotFoundException() {
        super("Reservasi tidak ditemukan");
    }
}
