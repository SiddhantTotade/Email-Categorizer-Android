package com.example.emailcategorizer.model;

public class EmailPayload {
    private String messageId;
    private String subject;
    private String body;

    public EmailPayload(String messageId, String subject, String body) {
        this.messageId = messageId;
        this.subject = subject;
        this.body = body;
    }
}
