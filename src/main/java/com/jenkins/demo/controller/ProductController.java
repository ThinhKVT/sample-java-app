package com.jenkins.demo.controller;

import com.jenkins.demo.model.CategoryListResponse;
import com.jenkins.demo.service.IProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    private final IProductService productService;

    public ProductController(IProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products/categorys")
    public CategoryListResponse getCategories() {
        return new CategoryListResponse(productService.getCategories());
    }
}
