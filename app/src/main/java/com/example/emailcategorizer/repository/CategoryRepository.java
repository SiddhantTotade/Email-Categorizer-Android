package com.example.emailcategorizer.repository;

import com.example.emailcategorizer.api.CategoryApi;

import retrofit2.Call;

public class CategoryRepository {

    private final CategoryApi api;

    public CategoryRepository(CategoryApi api) {
        this.api = api;
    }

    public Call<String> getCategory(String messageId) {
        return api.getCategory(messageId);
    }
}
