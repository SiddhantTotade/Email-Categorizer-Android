package com.example.emailcategorizer.model;

public class CategorizedEmail {
    private String messageId;
    private String category;
    private float confidence;

    public String getMessageId() {
        return messageId;
    }

    public String getCategory() {
        return category;
    }

    public float getConfidence() {
        return confidence;
    }
}
