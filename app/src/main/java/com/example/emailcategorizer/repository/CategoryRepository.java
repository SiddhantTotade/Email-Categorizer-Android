package com.example.emailcategorizer.repository;

import com.example.emailcategorizer.api.CategoryApi;
import com.example.emailcategorizer.network.RetrofitClient;

import retrofit2.Call;

public class CategoryRepository {

    private final CategoryApi api;

    public CategoryRepository() {
        api = RetrofitClient.getClient().create(CategoryApi.class);
    }

    public Call<String> getCategory(String messageId) {
        return api.getCategory(messageId);
    }
}
