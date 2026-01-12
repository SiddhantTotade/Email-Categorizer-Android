package com.example.emailcategorizer.api;

import com.example.emailcategorizer.model.GmailPageResponse;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface EmailApi {

    @GET("/api/emails/{userId}")
    Call<GmailPageResponse> getEmails(
            @Path("userId") String userId,
            @Query("pageToken") String pageToken
    );
}
