package com.koda.kodastore.product.services;

import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.koda.kodastore.common.aspect.TrackExecutionTime;
import com.koda.kodastore.common.dtos.PageResponse;
import com.koda.kodastore.product.config.ProductProperties;
import com.koda.kodastore.product.dtos.ProductCatalogResponse;
import com.koda.kodastore.product.dtos.ProductResponse;
import com.koda.kodastore.product.exception.InvalidProductRequestException;
import com.koda.kodastore.product.models.Product;
import com.koda.kodastore.product.repositories.ProductRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class ProductQueryService {

        private final ProductRepository repository;
        private final ProductProperties properties;

        private static final Set<String> SORTABLE_FIELDS = Set.of(
                        "id",
                        "name",
                        "price",
                        "stock");

        private Pageable createPageable(
                        int page,
                        int size,
                        String sortBy,
                        Sort.Direction direction) {
                if (page < 0) {
                        throw new InvalidProductRequestException(
                                        "Page must be greater than or equal to zero");
                }

                if (size < 1 || size > properties.maxPageSize()) {
                        throw new InvalidProductRequestException(
                                        "Page size must be between 1 and "
                                                        + properties.maxPageSize());
                }

                if (sortBy == null || !SORTABLE_FIELDS.contains(sortBy)) {
                        throw new InvalidProductRequestException(
                                        "Unsupported sorting field");
                }

                if (direction == null) {
                        throw new InvalidProductRequestException(
                                        "Sorting direction is required");
                }

                Sort sort = Sort.by(direction, sortBy);

                if (!"id".equals(sortBy)) {
                        sort = sort.and(Sort.by("id"));
                }

                return PageRequest.of(page, size, sort);
        }

        @TrackExecutionTime
        public PageResponse<ProductResponse> findByCategory(
                        long categoryId,
                        int page,
                        int size) {
                if (categoryId <= 0) {
                        throw new InvalidProductRequestException(
                                        "Category ID must be positive");
                }

                Pageable pageable = createPageable(
                                page,
                                size,
                                "id",
                                Sort.Direction.ASC);

                log.debug(
                                "Finding products by categoryId={}, page={}, size={}",
                                categoryId,
                                page,
                                size);

                Page<Product> result = repository.findByCategory_Id(categoryId, pageable);

                Page<ProductResponse> response = result.map(ProductResponse::from);

                return PageResponse.from(response);
        }

        @TrackExecutionTime
        public PageResponse<ProductResponse> search(
                        String keyword,
                        long categoryId,
                        int page,
                        int size,
                        String sortBy,
                        Sort.Direction direction) {

                if (categoryId < 0) {
                        throw new InvalidProductRequestException(
                                        "Category ID cannot be negative");
                }

                String normalizedKeyword = keyword == null ? "" : keyword.strip();

                if (normalizedKeyword.length() > 120) {
                        throw new InvalidProductRequestException(
                                        "Search keyword must not exceed 120 characters");
                }

                Pageable pageable = createPageable(
                                page,
                                size,
                                sortBy,
                                direction);

                log.debug(
                                "Searching products: categoryId={}, page={}, size={}, sort={}",
                                categoryId,
                                page,
                                size,
                                pageable.getSort());

                Page<Product> result = repository.searchProducts(
                                categoryId,
                                normalizedKeyword,
                                pageable);
                return PageResponse.from(
                                result.map(ProductResponse::from));
        }

        // LAZY N+1 QUERY PROBLEM
        public PageResponse<ProductCatalogResponse> findCatalogLazy(
                        int page, int size) {
                var pageable = createPageable(page, size,
                                "id",
                                Sort.Direction.DESC);
                var products = repository.findAll(pageable);
                return PageResponse.from(
                                products.map(ProductCatalogResponse::from));
        }

        // FETCh JOIN
        @TrackExecutionTime
        public PageResponse<ProductCatalogResponse> findCatalogFetchJoin(
                        int page, int size) {
                var pageable = createPageable(page, size,
                                "id", Sort.Direction.DESC);
                var products = repository.findCatalogWithFetchJoin(pageable);
                return PageResponse.from(
                                products.map(ProductCatalogResponse::from));
        }

        // ENTITY GRAPH
        @TrackExecutionTime
        public PageResponse<ProductCatalogResponse> findCatalogGraph(int page, int size) {
                var pageable = createPageable(page, size,
                                "id", Sort.Direction.DESC);
                return PageResponse.from(
                                repository.findAllBy(pageable)
                                                .map(ProductCatalogResponse::from));
        }

        // DTO PROJECTION
        @TrackExecutionTime
        public PageResponse<ProductCatalogResponse> findCatalog(int page, int size) {
                var pageable = createPageable(page, size,
                                "id", Sort.Direction.DESC);
                return PageResponse.from(
                                repository.findCatalogProjection(pageable));
        }
}
