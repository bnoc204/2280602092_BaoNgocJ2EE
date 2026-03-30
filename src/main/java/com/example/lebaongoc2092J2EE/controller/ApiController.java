package com.example.lebaongoc2092J2EE.controller;

import com.example.lebaongoc2092J2EE.entity.Product;
import com.example.lebaongoc2092J2EE.entity.Category;
import com.example.lebaongoc2092J2EE.service.ProductService;
import com.example.lebaongoc2092J2EE.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ApiController {
    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    /**
     * Get all products with pagination and filtering
     */
    @GetMapping("/products")
    public ResponseEntity<Map<String, Object>> getProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int pageSize,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer categoryId,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDirection) {

        Page<Product> products;
        Category selectedCategory = null;

        if (categoryId != null && categoryId > 0) {
            selectedCategory = categoryService.getCategoryById(categoryId);
        }

        if ((keyword != null && !keyword.isEmpty()) || selectedCategory != null) {
            products = productService.searchAndFilterProducts(keyword, selectedCategory, page, pageSize, sortBy, sortDirection);
        } else {
            products = productService.getAllProductsSorted(page, pageSize, sortBy, sortDirection);
        }

        Map<String, Object> response = new HashMap<>();
        response.put("products", products.getContent());
        response.put("currentPage", page);
        response.put("totalPages", products.getTotalPages());
        response.put("totalItems", products.getTotalElements());
        response.put("pageSize", pageSize);

        return ResponseEntity.ok(response);
    }

    /**
     * Get all categories
     */
    @GetMapping("/categories")
    public ResponseEntity<List<Category>> getCategories() {
        return ResponseEntity.ok(categoryService.getAllCategories());
    }

    /**
     * Get single product by ID
     */
    @GetMapping("/products/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable Integer id) {
        Product product = productService.getProductById(id);
        if (product != null) {
            return ResponseEntity.ok(product);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Search products by keyword
     */
    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> searchProducts(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int pageSize) {

        Page<Product> products = productService.searchProducts(keyword, page, pageSize);

        Map<String, Object> response = new HashMap<>();
        response.put("products", products.getContent());
        response.put("currentPage", page);
        response.put("totalPages", products.getTotalPages());
        response.put("totalItems", products.getTotalElements());
        response.put("keyword", keyword);

        return ResponseEntity.ok(response);
    }

    /**
     * Get products by category
     */
    @GetMapping("/products/category/{categoryId}")
    public ResponseEntity<Map<String, Object>> getProductsByCategory(
            @PathVariable Integer categoryId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int pageSize) {

        Category category = categoryService.getCategoryById(categoryId);
        if (category == null) {
            return ResponseEntity.notFound().build();
        }

        Page<Product> products = productService.getProductsByCategory(category, page, pageSize);

        Map<String, Object> response = new HashMap<>();
        response.put("products", products.getContent());
        response.put("category", category);
        response.put("currentPage", page);
        response.put("totalPages", products.getTotalPages());
        response.put("totalItems", products.getTotalElements());

        return ResponseEntity.ok(response);
    }

    /**
     * Get health check
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("message", "Product Management API is running");
        response.put("timestamp", java.time.LocalDateTime.now().toString());
        return ResponseEntity.ok(response);
    }
}
