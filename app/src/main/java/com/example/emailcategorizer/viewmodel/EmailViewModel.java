package com.example.emailcategorizer.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.emailcategorizer.api.EmailApi;
import com.example.emailcategorizer.model.GmailPageResponse;
import com.example.emailcategorizer.model.Email;
import com.example.emailcategorizer.network.RetrofitClient;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EmailViewModel extends ViewModel {

    private final EmailApi emailApi;
    private final MutableLiveData<List<Email>> emails = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<Boolean> loading = new MutableLiveData<>(false);

    public EmailViewModel() {
        emailApi = RetrofitClient.getClient().create(EmailApi.class);
    }

    public LiveData<List<Email>> getEmails() { return emails; }
    public LiveData<Boolean> isLoading() { return loading; }

    public void fetchEmails() {
        loading.setValue(true);

        emailApi.getEmails().enqueue(new Callback<GmailPageResponse>() {
            @Override
            public void onResponse(Call<GmailPageResponse> call, Response<GmailPageResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    emails.setValue(response.body().getEmails());
                } else {
                    emails.setValue(new ArrayList<>());
                }
                loading.setValue(false);
            }

            @Override
            public void onFailure(Call<GmailPageResponse> call, Throwable t) {
                emails.setValue(new ArrayList<>());
                loading.setValue(false);
            }
        });
    }
}
