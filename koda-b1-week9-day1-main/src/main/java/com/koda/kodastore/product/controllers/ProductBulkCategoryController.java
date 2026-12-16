package com.koda.kodastore.product.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.koda.kodastore.product.dtos.BulkAssignProductCategoryRequest;
import com.koda.kodastore.product.services.ProductCategoryService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Tag(name = "Product Category Management")
@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductBulkCategoryController {
    private final ProductCategoryService service;

    @Operation(summary = "Assign category to multiple products")
    @PutMapping("/bulk-category")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void assignBulk(@Valid @RequestBody BulkAssignProductCategoryRequest request) {
        service.assignBulk(request.productIds(),
                request.categoryId());
    }
}
