package com.example.emailcategorizer.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import com.example.emailcategorizer.repository.CategoryRepository;
import com.example.emailcategorizer.Email;

import java.util.ArrayList;
import java.util.List;

public class EmailViewModel extends ViewModel {
    private final CategoryRepository repository = new CategoryRepository();

    private final MutableLiveData<List<Email>> emailsLiveData = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>(true);

    public LiveData<List<Email>> getEmailsLiveData() {
        return emailsLiveData;
    }

    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }

    // Fetch emails from backend
    public void fetchEmails() {
        isLoading.setValue(true);
        repository.getAllEmails().enqueue(new Callback<List<Email>>() {
            @Override
            public void onResponse(Call<List<Email>> call, Response<List<Email>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    emailsLiveData.setValue(response.body());
                } else {
                    emailsLiveData.setValue(new ArrayList<>());
                }
                isLoading.setValue(false);
            }

            @Override
            public void onFailure(Call<List<Email>> call, Throwable t) {
                emailsLiveData.setValue(new ArrayList<>());
                isLoading.setValue(false);
            }
        });
    }
}
