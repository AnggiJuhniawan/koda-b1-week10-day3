package com.koda.kodastore.product.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.koda.kodastore.product.dtos.AssignProductCategoryRequest;
import com.koda.kodastore.product.dtos.ProductCategoryResponse;
import com.koda.kodastore.product.services.ProductCategoryService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/products/{id}/category")
@RequiredArgsConstructor
public class ProductCategoryController {
    private final ProductCategoryService service;

    @PutMapping
    public ResponseEntity<ProductCategoryResponse> assignCategory(
            @PathVariable("id") @Positive long id, @Valid @RequestBody AssignProductCategoryRequest request) {
        var response = service.assignCategory(id, request.categoryId());

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ProductCategoryResponse> findCategory(@PathVariable("id") @Positive long id) {
        var response = service.findCategory(id);
        return ResponseEntity.ok(response);
    }

}
