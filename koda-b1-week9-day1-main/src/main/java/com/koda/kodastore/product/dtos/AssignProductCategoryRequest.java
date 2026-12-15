package com.koda.kodastore.product.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AssignProductCategoryRequest(
        @NotNull(message = "Category ID is required") @Positive(message = "Category Id must be positive") Long categoryId) {
}
