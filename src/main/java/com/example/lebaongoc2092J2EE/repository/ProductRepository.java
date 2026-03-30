package com.example.lebaongoc2092J2EE.repository;

import com.example.lebaongoc2092J2EE.entity.Product;
import com.example.lebaongoc2092J2EE.entity.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
    // Search by name
    Page<Product> findByNameContainingIgnoreCase(String keyword, Pageable pageable);

    // Filter by category
    Page<Product> findByCategory(Category category, Pageable pageable);

    // Search by name with category filter
    Page<Product> findByNameContainingIgnoreCaseAndCategory(String keyword, Category category, Pageable pageable);
}
