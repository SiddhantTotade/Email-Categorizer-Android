//package com.example.emailcategorizer.repository;
//
//import com.example.emailcategorizer.api.CategoryApi;
//import com.example.emailcategorizer.network.RetrofitClient;
//
//import retrofit2.Call;
//
//public class CategoryRepository {
//
//    private final CategoryApi categoryApi;
//
//    public CategoryRepository() {
//        categoryApi = RetrofitClient.getClient().create(CategoryApi.class);
//    }
//
//    public Call<String> getCategory(String messageId) {
//        return categoryApi.getCategory(messageId);
//    }
//}


package com.example.emailcategorizer.repository;

import com.example.emailcategorizer.api.CategoryApi;
import com.example.emailcategorizer.model.*;
import com.example.emailcategorizer.network.RetrofitClient;

import java.util.List;

import retrofit2.Call;

public class CategoryRepository {

    private final CategoryApi api;

    public CategoryRepository() {
        api = RetrofitClient.getClient().create(CategoryApi.class);
    }

    public Call<BatchResponse> categorize(BatchRequest request) {
        return api.categorize(request);
    }
}
