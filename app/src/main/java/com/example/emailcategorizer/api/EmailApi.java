// File: app/src/main/java/com/example/emailcategorizer/network/EmailApi.java
package com.example.emailcategorizer.network;

import com.example.emailcategorizer.model.GmailPageResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;

public interface EmailApi {

    @GET("api/emails/me")
    Call<GmailPageResponse> getEmails(@Header("Authorization") String authHeader);
}
