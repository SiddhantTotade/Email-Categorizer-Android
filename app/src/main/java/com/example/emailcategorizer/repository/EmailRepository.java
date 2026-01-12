package com.example.emailcategorizer.repository;

import com.example.emailcategorizer.api.EmailApi;
import com.example.emailcategorizer.model.GmailPageResponse;
import com.example.emailcategorizer.network.RetrofitClient;

import retrofit2.Call;

public class EmailRepository {

    private final EmailApi api;

    public EmailRepository() {
        api = RetrofitClient.getClient().create(EmailApi.class);
    }

    public Call<GmailPageResponse> getEmails(String userId, String pageToken) {
        return api.getEmails(userId, pageToken);
    }
}
