package com.example.emailcategorizer.repository;

import com.example.emailcategorizer.api.EmailApi;
import com.example.emailcategorizer.model.GmailPageResponse;
import com.example.emailcategorizer.network.RetrofitClient;

import retrofit2.Call;

public class EmailRepository {

    private final EmailApi emailApi;

    public EmailRepository() {
        emailApi = RetrofitClient.getClient().create(EmailApi.class);
    }

    public Call<GmailPageResponse> fetchEmails(String pageToken) {
        return emailApi.getEmails(pageToken);
    }
}
