package com.jenkins.demo.controller;

import com.jenkins.demo.model.CategoryResponse;
import com.jenkins.demo.service.ICategoryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    private final ICategoryService categoryService;

    public ProductController(ICategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/products/categories")
    public CategoryResponse getCategories() {
        return categoryService.getCategories();
    }
}
