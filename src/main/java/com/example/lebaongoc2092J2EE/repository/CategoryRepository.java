package com.example.lebaongoc2092J2EE.repository;

import com.example.lebaongoc2092J2EE.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
}
