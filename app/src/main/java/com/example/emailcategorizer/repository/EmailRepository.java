package com.example.emailcategorizer.repository;

import com.example.emailcategorizer.model.GmailPageResponse;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

public interface EmailRepository {

    @GET("users/me/messages")
    Call<GmailPageResponse> getEmails(
            @Header("Authorization") String authHeader,
            @Query("pageToken") String pageToken
    );
}
