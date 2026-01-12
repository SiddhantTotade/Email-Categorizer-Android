package com.example.emailcategorizer.api;

import com.example.emailcategorizer.model.Email;
import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface CategoryApi {

    @GET("/api/emails/{userId}")
    Call<List<Email>> getEmails(
            @Path("userId") String userId,
            @Query("pageToken") String pageToken
    );

    @GET("/api/category/{messageId}")
    Call<String> getCategory(
            @Path("messageId") String messageId
    );
}
