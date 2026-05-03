package com.jenkins.demo.model;

import java.util.List;

public class CategoryListResponse extends BaseResponse {
    private List<Category> categories;

    public CategoryListResponse() {
        super();
    }

    public CategoryListResponse(List<Category> categories) {
        super();
        this.categories = categories;
    }

    @Override
    public String getResponseType() {
        return "CategoryListResponse";
    }

    public List<Category> getCategories() {
        return categories;
    }

    public void setCategories(List<Category> categories) {
        this.categories = categories;
    }
}
