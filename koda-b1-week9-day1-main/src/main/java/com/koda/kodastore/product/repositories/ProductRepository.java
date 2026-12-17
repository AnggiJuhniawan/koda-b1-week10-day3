package com.koda.kodastore.product.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.koda.kodastore.product.dtos.ProductCatalogResponse;
import com.koda.kodastore.product.models.Product;

import jakarta.persistence.LockModeType;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // Optional<Product> findById(long id);
    // List<Product> findAfter(long afterid, int limit);
    // Product create(String name, BigDecimal price, int stock);
    // boolean insertIfAbsent(Product product);
    // Optional<Product> update(Product product);
    // boolean deleteById(long id);

    // Select * from products where id > ? ORDER BY id ASC LIMIT ?
    List<Product> findByIdGreaterThanOrderByIdAsc(
            Long afterId, Pageable pageable);

    // Select * from products WHERE category_id = ?
    // Order By id ASC
    // LIMIT ? OFFSET ?;
    Page<Product> findByCategory_Id(Long categoryId, Pageable pageable);

    // Page<Product> findByNameContainingIgnoreCase(String keyword, Pageable
    // pageable);

    // Page<Product> findByStockGreaterThan(int stock, Pageable pageable);

    // long countByCategory_id(Long categoryId);

    // boolean existsByCategory_id(Long categoryId);
    // JPQL
    @Query(value = """
            SELECT p
            FROM Product p
            LEFT JOIN p.category c
            WHERE (:categoryId = 0 OR c.id = :categoryId)
                AND (:keyword = ''
                    OR LOCATE(LOWER(:keyword), LOWER(p.name)) > 0
                )
            """, countQuery = """
            SELECT COUNT(p)
            FROM Product p
            LEFT JOIN p.category c
            WHERE (:categoryId = 0 OR c.id = :categoryId)
                AND (:keyword = ''
                    OR LOCATE(LOWER(:keyword), LOWER(p.name)) > 0
                )
            """)
    Page<Product> searchProducts(
            @Param("categoryId") long categoryId,
            @Param("keyword") String keyword,
            Pageable pageable);

    // FETCH JOIN
    @Query(value = """
            SELECT p
            FROM Product p
            LEFT JOIN FETCH p.category
            """, countQuery = """
            SELECT COUNT(p)
            FROM Product p
            """)
    Page<Product> findCatalogWithFetchJoin(Pageable pageable);

    // ENtityGraph
    @EntityGraph(attributePaths = "category") // private Category category;
    Page<Product> findAllBy(Pageable pageable);

    @EntityGraph(attributePaths = "category")
    Optional<Product> findOneById(Long id);

    // DTO Projection
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query(value = """
            SELECT new com.koda.kodastore.product.dtos.ProductCatalogResponse(
                p.id, p.name, p.price,
                CASE WHEN p.stock > 0 THEN true ELSE false END,
                c.name
            ) FROM Product p
             LEFT JOIN p.category c
            """, countQuery = """
            SELECT COUNT(p)
            FROM Product p
            """)
    Page<ProductCatalogResponse> findCatalogProjection(Pageable pageable);

    @Modifying
    @Query("update Product p " +
            "set p.stock = p.stock - :qty, p.version = p.version + 1 "
            + "where p.id = :id and :qty > 0 and p.stock >= :qty")
    int reserveIfAvailable(@Param("id") long id, @Param("qty") int quantity);

    @Modifying
    @Query("update Product p " +
            "set p.stock = p.stock + :qty, p.version = p.version + 1 "
            + "where p.id = :id and :qty > 0 and p.stock <= 1000000 - :qty")
    int restoreStock(@Param("id") long id, @Param("qty") int quantity);
}
