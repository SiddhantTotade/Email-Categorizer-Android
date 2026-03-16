package com.example.emailcategorizer.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.emailcategorizer.model.Email;
import com.example.emailcategorizer.model.GmailPageResponse;
import com.example.emailcategorizer.repository.EmailRepository;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EmailViewModel extends ViewModel {

    private final EmailRepository repository;

    private final MutableLiveData<List<Email>> emails = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<Boolean> loading = new MutableLiveData<>(false);
    private final MutableLiveData<Boolean> paging = new MutableLiveData<>(false);

    private String nextPageToken = null;
    private final int BUFFER_SIZE = 20;  // number of emails to show initially

    public EmailViewModel() {
        repository = new EmailRepository();
    }

    public LiveData<List<Email>> getEmails() { return emails; }
    public LiveData<Boolean> isLoading() { return loading; }
    public LiveData<Boolean> isPaging() { return paging; }

    public boolean hasNextPage() {
        return nextPageToken != null && !nextPageToken.isEmpty();
    }

    public void fetchInitialEmails() {
        if (Boolean.TRUE.equals(loading.getValue())) return;
        loading.setValue(true);

        fetchPositiveEmailsRecursively();
    }

    private void fetchPositiveEmailsRecursively() {
        repository.fetchEmails(nextPageToken).enqueue(new Callback<GmailPageResponse>() {
            @Override
            public void onResponse(Call<GmailPageResponse> call, Response<GmailPageResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Email> current = emails.getValue();
                    if (current == null) current = new ArrayList<>();

                    List<Email> newEmails = response.body().getEmails();
                    if (newEmails != null) {
                        current.addAll(newEmails);
                        emails.setValue(current);
                    }

                    nextPageToken = response.body().getNextPageToken();

                    // If we still don't have 20 emails and there is next page, fetch next
                    if (current.size() < BUFFER_SIZE && nextPageToken != null) {
                        fetchPositiveEmailsRecursively();
                        return;
                    }
                }
                loading.setValue(false);
            }

            @Override
            public void onFailure(Call<GmailPageResponse> call, Throwable t) {
                t.printStackTrace();
                loading.setValue(false);
            }
        });
    }

    public void fetchMoreEmails() {
        if (Boolean.TRUE.equals(paging.getValue()) || nextPageToken == null) return;
        paging.setValue(true);

        repository.fetchEmails(nextPageToken).enqueue(new Callback<GmailPageResponse>() {
            @Override
            public void onResponse(Call<GmailPageResponse> call, Response<GmailPageResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Email> current = emails.getValue();
                    if (current == null) current = new ArrayList<>();
                    List<Email> newEmails = response.body().getEmails();
                    if (newEmails != null) current.addAll(newEmails);
                    emails.setValue(current);
                    nextPageToken = response.body().getNextPageToken();
                }
                paging.setValue(false);
            }

            @Override
            public void onFailure(Call<GmailPageResponse> call, Throwable t) {
                t.printStackTrace();
                paging.setValue(false);
            }
        });
    }
}
