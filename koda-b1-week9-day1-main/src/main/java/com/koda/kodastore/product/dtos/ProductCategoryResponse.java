package com.koda.kodastore.product.dtos;

import com.koda.kodastore.categories.models.Category;
import com.koda.kodastore.product.models.Product;

public record ProductCategoryResponse(
        Long productId,
        Long categoryId,
        String categoryName) {
    public static ProductCategoryResponse from(Product product) {
        Category category = product.getCategory();

        if (category == null) {
            return new ProductCategoryResponse(product.getId(), null, null);
        }
        return new ProductCategoryResponse(
                product.getId(),
                category.getId(),
                category.getName());
    }
}
