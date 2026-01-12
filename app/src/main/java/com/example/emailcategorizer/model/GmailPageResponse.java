package com.example.emailcategorizer.model;

import java.util.List;

public class GmailPageResponse {

    private List<Email> emails;
    private String nextPageToken;

    // Getter and Setter for emails
    public List<Email> getEmails() {
        return emails;
    }

    public void setEmails(List<Email> emails) {
        this.emails = emails;
    }

    // Getter and Setter for nextPageToken
    public String getNextPageToken() {
        return nextPageToken;
    }

    public void setNextPageToken(String nextPageToken) {
        this.nextPageToken = nextPageToken;
    }
}
