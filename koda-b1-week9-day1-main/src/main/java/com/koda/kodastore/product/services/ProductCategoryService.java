package com.koda.kodastore.product.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.koda.kodastore.categories.exception.CategoryNotFoundException;
import com.koda.kodastore.categories.models.Category;
import com.koda.kodastore.categories.repositories.CategoryRepository;
import com.koda.kodastore.common.aspect.TrackExecutionTime;
import com.koda.kodastore.product.dtos.ProductCategoryResponse;
import com.koda.kodastore.product.exception.ProductNotFoundException;
import com.koda.kodastore.product.models.Product;
import com.koda.kodastore.product.repositories.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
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
        Product product = requireProduct(productId);
        return ProductCategoryResponse.from(product);
    }

}
