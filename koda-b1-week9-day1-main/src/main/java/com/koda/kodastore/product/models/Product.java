package com.koda.kodastore.product.models;

import java.math.BigDecimal;

import com.koda.kodastore.categories.models.Category;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Getter
@ToString(onlyExplicitlyIncluded = true)
@Table(name = "products")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Product {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @ToString.Include
        @Column(name = "id")
        private Long id;

        @ToString.Include
        @NotBlank(message = "Product name is required")
        @Size(max = 120)
        @Column(name = "name", nullable = false, length = 120)
        private String name;

        @NotNull
        @DecimalMin("0.1")
        @Digits(integer = 12, fraction = 2)
        @Column(name = "price", nullable = false, precision = 14, scale = 2)
        private BigDecimal price;

        @PositiveOrZero
        @Max(1_000_000)
        @Column(name = "stock", nullable = false)
        private int stock;

        @Version
        @Column(name = "version", nullable = false)
        private Long version;

        @ManyToOne(fetch = FetchType.LAZY, optional = true)
        @JoinColumn(name = "category_id", nullable = true)
        private Category category;

        public Product(String name, BigDecimal price, int stock) {
                updateDetails(name, price, stock);
        }

        public void updateDetails(String name, BigDecimal price, int stock) {
                this.name = name;
                this.price = price;
                this.stock = stock;
        }

        public void assignCategory(Category category) {
                this.category = category;
        }
}
