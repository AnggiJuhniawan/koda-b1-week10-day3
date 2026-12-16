package com.koda.kodastore.product.dtos;

import java.util.List;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record BulkAssignProductCategoryRequest(
        @NotEmpty(message = "Product IDs are required") @Size(max = 100) List<@NotNull @Positive Long> productIds,
        @NotNull(message = "Category ID is Required") @Positive Long categoryId) {

}
