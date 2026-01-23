package com.example.emailcategorizer.api;

import com.example.emailcategorizer.model.BatchRequest;
import com.example.emailcategorizer.model.BatchResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface CategoryApi {

    @POST("categorize/batch")
    Call<BatchResponse> categorize(@Body BatchRequest request);
}
