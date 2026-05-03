package com.jenkins.demo.service;

import com.jenkins.demo.model.Category;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService implements IProductService {

    @Override
    public List<Category> getCategories() {
        List<Category> categories = new ArrayList<>();
        categories.add(new Category(1L, "Electronics", "Electronic devices and gadgets"));
        categories.add(new Category(2L, "Clothing", "Apparel and fashion items"));
        categories.add(new Category(3L, "Home & Garden", "Home improvement and garden products"));
        categories.add(new Category(4L, "Books", "Books and reading materials"));
        categories.add(new Category(5L, "Sports", "Sports equipment and accessories"));
        return categories;
    }
}
