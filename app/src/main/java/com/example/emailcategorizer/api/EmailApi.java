package com.example.emailcategorizer.api;

import com.example.emailcategorizer.model.GmailPageResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface EmailApi {
    @GET("api/emails/me")
    Call<GmailPageResponse> getEmails(@Query("pageToken") String pageToken);
}
