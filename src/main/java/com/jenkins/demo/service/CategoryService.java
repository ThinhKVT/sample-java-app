package com.jenkins.demo.service;

import com.jenkins.demo.model.Category;
import com.jenkins.demo.model.CategoryResponse;
import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.List;

@Service
public class CategoryService implements ICategoryService {

    @Override
    public CategoryResponse getCategories() {
        List<Category> categories = Arrays.asList(
                new Category(1L, "Electronics", "Electronic devices and gadgets"),
                new Category(2L, "Clothing", "Apparel and fashion items"),
                new Category(3L, "Books", "Physical and digital books"),
                new Category(4L, "Home & Garden", "Household and garden products"),
                new Category(5L, "Sports", "Sports equipment and fitness gear")
        );
        return new CategoryResponse(categories);
    }
}
