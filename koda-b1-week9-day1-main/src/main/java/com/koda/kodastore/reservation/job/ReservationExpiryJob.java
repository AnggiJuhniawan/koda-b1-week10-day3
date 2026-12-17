package com.koda.kodastore.reservation.job;

import java.time.Instant;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.domain.PageRequest;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.koda.kodastore.reservation.models.ReservationStatus;
import com.koda.kodastore.reservation.repositories.ReservationRepository;
import com.koda.kodastore.reservation.services.ReservationExpiryService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@ConditionalOnProperty(name = "kodastore.reservation.job-enabled", havingValue = "true", matchIfMissing = true)
@RequiredArgsConstructor
@Slf4j
public class ReservationExpiryJob {
    private final ReservationRepository reservationRepository;
    private final ReservationExpiryService expiryService;

    @Scheduled(fixedDelayString = "${kodastore.reservation.delay-ms:15000}")
    public void runBatch() {
        var ids = reservationRepository.findDueIds(
                ReservationStatus.HELD,
                Instant.now(),
                PageRequest.of(0, 50));
        for (long id : ids) {
            try {
                expiryService.expireOne(id);
            } catch (RuntimeException e) {
                log.error("Gagal memproses reservasi id={} jenis={}", id, e.getClass().getSimpleName());
            }
        }
    }
}
