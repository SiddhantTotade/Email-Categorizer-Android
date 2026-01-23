package com.example.emailcategorizer.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.emailcategorizer.model.BatchRequest;
import com.example.emailcategorizer.model.BatchResponse;
import com.example.emailcategorizer.model.CategorizedEmail;
import com.example.emailcategorizer.model.Email;
import com.example.emailcategorizer.model.EmailPayload;
import com.example.emailcategorizer.model.GmailPageResponse;
import com.example.emailcategorizer.repository.CategoryRepository;
import com.example.emailcategorizer.repository.EmailRepository;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EmailViewModel extends ViewModel {

    private final EmailRepository repository;

    private final MutableLiveData<List<Email>> emails =
            new MutableLiveData<>(new ArrayList<>());

    private final MutableLiveData<Boolean> loading =
            new MutableLiveData<>(false);

    private final MutableLiveData<Boolean> paging =
            new MutableLiveData<>(false);

    private final CategoryRepository categoryRepository = new CategoryRepository();


    private String nextPageToken = null;

    public EmailViewModel() {
        repository = new EmailRepository();
    }

    public LiveData<List<Email>> getEmails() {
        return emails;
    }

    public LiveData<Boolean> isLoading() {
        return loading;
    }

    public LiveData<Boolean> isPaging() {
        return paging;
    }

    public boolean hasNextPage() {
        return nextPageToken != null && !nextPageToken.isEmpty();
    }

    public void fetchEmails(boolean nextPage) {
        if (Boolean.TRUE.equals(loading.getValue())) return;

        loading.setValue(true);
        paging.setValue(nextPage);

        String token = nextPage ? nextPageToken : null;

        repository.fetchEmails(token).enqueue(new Callback<GmailPageResponse>() {
            @Override
            public void onResponse(Call<GmailPageResponse> call,
                                   Response<GmailPageResponse> response) {

                if (response.isSuccessful() && response.body() != null) {
                    List<Email> current = emails.getValue();
                    if (current == null || !nextPage) {
                        current = new ArrayList<>();
                    }

                    List<Email> newEmails = response.body().getEmails();
                    if(newEmails != null && !newEmails.isEmpty()){
                        current.addAll(newEmails);
                        categorizeEmails(newEmails);
                    }

                    if (response.body().getEmails() != null) {
                        current.addAll(response.body().getEmails());
                    }

                    emails.setValue(current);
                    nextPageToken = response.body().getNextPageToken();
                }

                loading.setValue(false);
                paging.setValue(false);
            }

            @Override
            public void onFailure(Call<GmailPageResponse> call, Throwable t) {
                loading.setValue(false);
                paging.setValue(false);
            }
        });
    }

    private void categorizeEmails(List<Email> emailList) {
        List<EmailPayload> payloads = new ArrayList<>();

        for (Email email : emailList) {
            payloads.add(
                    new EmailPayload(
                            email.getId(),
                            email.getSubject(),
                            email.getBody()
                    )
            );
        }

        BatchRequest batchRequest = new BatchRequest(payloads);

        categoryRepository.categorize(batchRequest)
                .enqueue(new Callback<BatchResponse>() {
                    @Override
                    public void onResponse(Call<BatchResponse> call,
                                           Response<BatchResponse> response) {

                        if (response.isSuccessful() && response.body() != null) {
                            List<Email> current = emails.getValue();
                            if (current == null) return;

                            for (CategorizedEmail result : response.body().getResults()) {
                                for (Email email : current) {
                                    if (email.getId().equals(result.getMessageId())) {
                                        email.setCategory(result.getCategory());
                                    }
                                }
                            }

                            emails.postValue(new ArrayList<>(current));
                        }
                    }

                    @Override
                    public void onFailure(Call<BatchResponse> call, Throwable t) {
                        t.printStackTrace();
                    }
                });
    }

}
