package com.koda.kodastore.product.controllers;

import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.koda.kodastore.common.dtos.PageResponse;
import com.koda.kodastore.product.dtos.ProductResponse;
import com.koda.kodastore.product.services.ProductQueryService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;

@Tag(name = "Product Query", description = "Product filtering, sorting and pagination")
@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductQueryController {

    private final ProductQueryService service;

    @Operation(summary = "Find products by category")
    @GetMapping("/by-category/{categoryId}")
    public PageResponse<ProductResponse> findByCategory(
            @PathVariable("categoryId") @Positive long categoryId,
            @RequestParam(name = "page", defaultValue = "0") @Min(0) int page,
            @RequestParam(name = "size", defaultValue = "10") @Min(1) @Max(100) int size) {
        return service.findByCategory(
                categoryId,
                page,
                size);
    }

    @Operation(summary = "Search products with filtering and sorting")
    @GetMapping("/search")
    public PageResponse<ProductResponse> search(
            @RequestParam(name = "keyword", defaultValue = "") @Size(max = 120) String keyword,
            @RequestParam(name = "categoryId", defaultValue = "0") @PositiveOrZero long categoryId,
            @RequestParam(name = "page", defaultValue = "0") @Min(0) int page,
            @RequestParam(name = "size", defaultValue = "10") @Min(1) @Max(100) int size,
            @RequestParam(name = "sortBy", defaultValue = "id") String sortBy,
            @RequestParam(name = "direction", defaultValue = "ASC") Sort.Direction direction) {
        return service.search(
                keyword,
                categoryId,
                page,
                size,
                sortBy,
                direction);
    }
}