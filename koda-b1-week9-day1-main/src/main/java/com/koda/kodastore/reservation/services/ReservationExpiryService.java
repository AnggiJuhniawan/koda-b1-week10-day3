package com.koda.kodastore.reservation.services;

import java.time.Instant;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.koda.kodastore.reservation.repositories.ReservationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReservationExpiryService {
    private final ReservationRepository reservationRepository;
    private final StockService stockService;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public boolean expireOne(long id) {
        var row = reservationRepository.lockById(id).orElse(null);
        if (row == null || !row.expireIfDue(Instant.now())) {
            return false;
        }
        stockService.restore(row.getProductId(), row.getQuantity());
        return true;
    }
}
