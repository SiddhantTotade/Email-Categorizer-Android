package com.example.emailcategorizer.viewmodel;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.emailcategorizer.model.Email;
import com.example.emailcategorizer.model.GmailPageResponse;
import com.example.emailcategorizer.network.ApiClient;
import com.example.emailcategorizer.repository.EmailRepository;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EmailViewModel extends ViewModel {

    private final EmailRepository repository = ApiClient.getClient().create(EmailRepository.class);

    private final MutableLiveData<List<Email>> emails = new MutableLiveData<>(new ArrayList<>());
    public LiveData<List<Email>> getEmails() {
        return emails;
    }

    private final MutableLiveData<Boolean> loading = new MutableLiveData<>(false);
    public LiveData<Boolean> isLoading() {
        return loading;
    }

    public void fetchEmails(String accessToken) {
        loading.setValue(true);

        String bearerToken = "Bearer " + accessToken;

        repository.getEmails(bearerToken, null).enqueue(new Callback<GmailPageResponse>() {
            @Override
            public void onResponse(
                    Call<GmailPageResponse> call,
                    Response<GmailPageResponse> response
            ) {
                Log.d("EmailVM", "Response success: " + response.isSuccessful());

                if (response.isSuccessful()) {
                    Log.d(""+response);
                    if (response.body() != null && response.body().getEmails() != null) {
                        emails.setValue(response.body().getEmails());
                        Log.d(
                                "EmailVM",
                                "Emails count: " + response.body().getEmails().size()
                        );
                    } else {
                        emails.setValue(new ArrayList<>());
                        Log.d("EmailVM", "Emails list is null, setting empty list");
                    }

                } else {
                    try {
                        Log.d("EmailVM", "Failed: " + response.errorBody().string());
                    } catch (Exception e) {
                        Log.e("EmailVM", "Error reading errorBody", e);
                    }
                }

                loading.setValue(false);
            }


            @Override
            public void onFailure(Call<GmailPageResponse> call, Throwable t) {
                Log.e("EmailVM", "API failed", t);
                emails.setValue(new ArrayList<>());
                loading.setValue(false);
            }
        });
    }
}
