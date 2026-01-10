package com.example.emailcategorizer.repository;

import com.example.emailcategorizer.api.EmailApi;
import com.example.emailcategorizer.model.Email;
import com.example.emailcategorizer.network.RetrofitClient;

import java.util.List;

import retrofit2.Call;

public class EmailRepository {

    private final EmailApi api =
            RetrofitClient.getClient().create(EmailApi.class);

    public Call<List<Email>> getEmails(String userId, String pageToken) {
        return api.getEmails(userId, pageToken);
    }
}
