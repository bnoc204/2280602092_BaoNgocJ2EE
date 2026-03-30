package com.example.lebaongoc2092J2EE.service;

import com.example.lebaongoc2092J2EE.entity.Product;
import com.example.lebaongoc2092J2EE.entity.Category;
import com.example.lebaongoc2092J2EE.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    // Get all products with pagination
    public Page<Product> getAllProducts(int page, int pageSize) {
        Pageable pageable = PageRequest.of(page, pageSize);
        return productRepository.findAll(pageable);
    }

    // Get all products with sorting and pagination
    public Page<Product> getAllProductsSorted(int page, int pageSize, String sortBy, String direction) {
        Sort.Direction sortDirection = direction.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(page, pageSize, Sort.by(sortDirection, sortBy));
        return productRepository.findAll(pageable);
    }

    // Search products by keyword
    public Page<Product> searchProducts(String keyword, int page, int pageSize) {
        Pageable pageable = PageRequest.of(page, pageSize);
        return productRepository.findByNameContainingIgnoreCase(keyword, pageable);
    }

    // Search with sorting
    public Page<Product> searchProductsSorted(String keyword, int page, int pageSize, String sortBy, String direction) {
        Sort.Direction sortDirection = direction.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(page, pageSize, Sort.by(sortDirection, sortBy));
        return productRepository.findByNameContainingIgnoreCase(keyword, pageable);
    }

    // Filter by category
    public Page<Product> getProductsByCategory(Category category, int page, int pageSize) {
        Pageable pageable = PageRequest.of(page, pageSize);
        return productRepository.findByCategory(category, pageable);
    }

    // Filter by category with sorting
    public Page<Product> getProductsByCategorySorted(Category category, int page, int pageSize, String sortBy, String direction) {
        Sort.Direction sortDirection = direction.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(page, pageSize, Sort.by(sortDirection, sortBy));
        return productRepository.findByCategory(category, pageable);
    }

    // Search and filter combined
    public Page<Product> searchAndFilterProducts(String keyword, Category category, int page, int pageSize, String sortBy, String direction) {
        Sort.Direction sortDirection = direction.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(page, pageSize, Sort.by(sortDirection, sortBy));
        
        if (keyword != null && !keyword.isEmpty() && category != null) {
            return productRepository.findByNameContainingIgnoreCaseAndCategory(keyword, category, pageable);
        } else if (keyword != null && !keyword.isEmpty()) {
            return productRepository.findByNameContainingIgnoreCase(keyword, pageable);
        } else if (category != null) {
            return productRepository.findByCategory(category, pageable);
        } else {
            return productRepository.findAll(pageable);
        }
    }

    // Get single product
    public Product getProductById(Integer id) {
        return productRepository.findById(id).orElse(null);
    }

    // Save product
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    // Delete product
    public void deleteProduct(Integer id) {
        productRepository.deleteById(id);
    }
}
