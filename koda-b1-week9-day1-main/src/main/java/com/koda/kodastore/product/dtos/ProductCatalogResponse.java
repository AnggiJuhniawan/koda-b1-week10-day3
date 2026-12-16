package com.koda.kodastore.product.dtos;

import java.math.BigDecimal;

import com.koda.kodastore.categories.models.Category;
import com.koda.kodastore.product.models.Product;

import lombok.Builder;

@Builder
public record ProductCatalogResponse(
        Long id,
        String name,
        BigDecimal price,
        Boolean available,
        String categoryName) {

    public static ProductCatalogResponse from(Product product) {
        Category category = product.getCategory();

        return ProductCatalogResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .price(product.getPrice())
                .available(product.getStock() > 0)
                .categoryName(
                        category == null ? null : category.getName())
                .build();
    }
}
