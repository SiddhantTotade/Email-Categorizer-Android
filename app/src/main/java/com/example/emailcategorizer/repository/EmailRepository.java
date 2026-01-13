package com.example.emailcategorizer.repository;

import com.example.emailcategorizer.api.EmailApi;
import com.example.emailcategorizer.model.GmailPageResponse;

import retrofit2.Call;

public class EmailRepository {

    private final EmailApi api;

    public EmailRepository(EmailApi api) {
        this.api = api;
    }

    public Call<GmailPageResponse> getEmails(String token) {
        return api.getEmails();
    }
}
