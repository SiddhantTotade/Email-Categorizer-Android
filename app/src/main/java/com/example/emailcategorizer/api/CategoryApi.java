package com.example.emailcategorizer.api;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface CategoryApi {

    @GET("api/category/{messageId}")
    Call<String> getCategory(@Path("messageId") String messageId);
}
