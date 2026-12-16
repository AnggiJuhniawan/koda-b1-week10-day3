package com.koda.kodastore.product.services;

import java.util.HashSet;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.koda.kodastore.categories.exception.CategoryNotFoundException;
import com.koda.kodastore.categories.models.Category;
import com.koda.kodastore.categories.repositories.CategoryRepository;
import com.koda.kodastore.common.aspect.TrackExecutionTime;
import com.koda.kodastore.product.dtos.ProductCategoryResponse;
import com.koda.kodastore.product.exception.InvalidProductRequestException;
import com.koda.kodastore.product.exception.ProductNotFoundException;
import com.koda.kodastore.product.models.Product;
import com.koda.kodastore.product.repositories.ProductRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductCategoryService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    private Product requireProduct(long productId) {
        return productRepository
                .findById(productId)
                .orElseThrow(
                        () -> new ProductNotFoundException(productId));
    }

    private Category requireCategory(long categoryid) {
        return categoryRepository
                .findById(categoryid)
                .orElseThrow(
                        () -> new CategoryNotFoundException(categoryid));
    }

    @TrackExecutionTime
    @Transactional
    public ProductCategoryResponse assignCategory(
            long productId, long categoryId) {
        Product product = requireProduct(productId);
        Category category = requireCategory(categoryId);
        product.assignCategory(category);
        return ProductCategoryResponse.from(product);
    }

    @TrackExecutionTime
    @Transactional(readOnly = true)
    public ProductCategoryResponse findCategory(long productId) {
        return productRepository
                .findOneById(productId)
                .map(ProductCategoryResponse::from)
                .orElseThrow(
                        () -> new ProductNotFoundException(productId));
    }

    @TrackExecutionTime
    @Transactional
    public void assignBulk(
            List<Long> productIds,
            long categoryId) {
        if (productIds == null || productIds.isEmpty() || productIds.size() > 100) {
            throw new InvalidProductRequestException(
                    "Product IDs must contain between 1 and 100 items");
        }
        if (new HashSet<>(productIds).size() != productIds.size()) {
            throw new InvalidProductRequestException(
                    "Duplicate product IDs are not allowed");
        }
        Category category = requireCategory(categoryId);
        log.debug("Assigning categoryId={} to {} products", categoryId, productIds.size());

        for (Long productId : productIds) {
            if (productId == null || productId <= 0) {
                throw new InvalidProductRequestException("Product ID must be positive");
            }
            Product product = requireProduct(productId);
            product.assignCategory(category);
        }
    }
}
