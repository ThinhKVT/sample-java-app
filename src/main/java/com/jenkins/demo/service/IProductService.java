package com.jenkins.demo.service;

import com.jenkins.demo.model.Category;
import java.util.List;

public interface IProductService {
    List<Category> getCategories();
}
