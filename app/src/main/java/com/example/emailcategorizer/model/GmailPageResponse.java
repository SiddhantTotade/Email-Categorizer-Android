package com.example.emailcategorizer.model;

import java.util.List;

public class GmailPageResponse {
    private List<Email> emails;
    private String nextPageToken;

    public List<Email> getEmails() { return emails; }
    public String getNextPageToken() { return nextPageToken; }
}
