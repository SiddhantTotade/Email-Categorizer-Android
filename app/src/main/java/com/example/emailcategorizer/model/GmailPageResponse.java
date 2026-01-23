package com.example.emailcategorizer.model;

import java.util.List;

public class GmailPageResponse {
    private List<Email> emails;   // must match JSON key exactly
    private String nextPageToken;

    public List<Email> getEmails() { return emails; }
    public String getNextPageToken() { return nextPageToken; }

    public void setEmails(List<Email> emails) { this.emails = emails; }
    public void setNextPageToken(String nextPageToken) { this.nextPageToken = nextPageToken; }
}
