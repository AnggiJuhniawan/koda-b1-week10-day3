package com.koda.kodastore.reservation.repositories;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.koda.kodastore.reservation.models.ReservationStatus;
import com.koda.kodastore.reservation.models.StockReservation;

import jakarta.persistence.LockModeType;

public interface ReservationRepository extends JpaRepository<StockReservation, Long> {
    Optional<StockReservation> findByIdAndOwnerId(long id, long ownerId);

    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    @Query("select r.id from StockReservation r "
            + "where r.status = :status and r.expiresAt <= :now "
            + "order by r.expiresAt, r.id")
    List<Long> findDueIds(@Param("status") ReservationStatus status, @Param("now") Instant now, Pageable pageable);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select r from StockReservation r where r.id = :id")
    Optional<StockReservation> lockById(@Param("id") long id);
}
