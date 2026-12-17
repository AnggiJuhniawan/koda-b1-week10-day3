package com.koda.kodastore.reservation.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.koda.kodastore.product.exception.ProductNotFoundException;
import com.koda.kodastore.product.repositories.ProductRepository;
import com.koda.kodastore.reservation.exception.ReservationConflicException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(propagation = Propagation.MANDATORY)
public class StockService {
    private final ProductRepository productRepository;

    public void take(long productId, int quantity) {
        if (quantity < 1 || quantity > 100)
            throw new IllegalArgumentException("Jumlah harus 1 - 100");

        int changed = productRepository.reserveIfAvailable(productId, quantity);
        if (changed == 1)
            return;

        if (!productRepository.existsById(productId))
            throw new ProductNotFoundException(productId);
        throw new ReservationConflicException();
    }

    public void restore(long productId, int quantity) {
        if (quantity < 1 || productRepository.restoreStock(productId, quantity) != 1)
            throw new IllegalStateException("Pengembalian stock tidak Konsisten");
    }
}
