package com.jenkins.demo.model;

import java.util.List;

public class CategoryResponse extends BaseResponse {
    private List<Category> categories;

    public CategoryResponse() {
        super();
    }

    public CategoryResponse(List<Category> categories) {
        super();
        this.categories = categories;
    }

    @Override
    public String getResponseType() {
        return "CategoryResponse";
    }

    public List<Category> getCategories() { return categories; }
    public void setCategories(List<Category> categories) { this.categories = categories; }
}
