package com.koda.kodastore.categories.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.koda.kodastore.categories.models.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
