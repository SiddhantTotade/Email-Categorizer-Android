package com.example.emailcategorizer.model;

import java.util.List;

public class BatchRequest {
    private List<EmailPayload> emails;

    public BatchRequest(List<EmailPayload> emails) {
        this.emails = emails;
    }

    public List<EmailPayload> getEmails() {
        return emails;
    }

    public void setEmails(List<EmailPayload> emails) {
        this.emails = emails;
    }
}
