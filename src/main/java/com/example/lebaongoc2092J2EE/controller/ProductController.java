package com.example.lebaongoc2092J2EE.controller;

import com.example.lebaongoc2092J2EE.entity.Category;
import com.example.lebaongoc2092J2EE.entity.Product;
import com.example.lebaongoc2092J2EE.service.ProductService;
import com.example.lebaongoc2092J2EE.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.HttpSession;

import java.util.List;

@Controller
@RequestMapping("")
public class ProductController {
    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/")
    public String index(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int pageSize,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String categoryId,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDirection,
            HttpSession session,
            Model model) {

        Page<Product> products;
        Category selectedCategory = null;

        // If category is selected
        if (categoryId != null && !categoryId.isEmpty() && !categoryId.equals("0")) {
            Integer catId = Integer.parseInt(categoryId);
            selectedCategory = categoryService.getCategoryById(catId);
        }

        // Search and filter logic
        if ((keyword != null && !keyword.isEmpty()) || selectedCategory != null) {
            products = productService.searchAndFilterProducts(keyword, selectedCategory, page, pageSize, sortBy, sortDirection);
        } else {
            // Get all products with sorting and pagination
            products = productService.getAllProductsSorted(page, pageSize, sortBy, sortDirection);
        }

        // Get all categories for dropdown
        List<Category> categories = categoryService.getAllCategories();

        // Add to model
        model.addAttribute("products", products.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", products.getTotalPages());
        model.addAttribute("totalItems", products.getTotalElements());
        model.addAttribute("categories", categories);
        model.addAttribute("keyword", keyword != null ? keyword : "");
        model.addAttribute("selectedCategory", selectedCategory != null ? selectedCategory.getId() : "");
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("sortDirection", sortDirection);

        // Add session info
        model.addAttribute("userId", session.getAttribute("userId"));
        model.addAttribute("userName", session.getAttribute("userName"));
        model.addAttribute("userEmail", session.getAttribute("userEmail"));

        return "index";
    }
}
