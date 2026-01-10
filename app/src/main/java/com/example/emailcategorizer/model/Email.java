package com.example.emailcategorizer.model;

public class Email {

    private String id;
    private String from;
    private String subject;
    private String snippet;
    private String category;

    // REQUIRED empty constructor for Retrofit
    public Email() {}

    public Email(String id, String from, String subject, String snippet, String category) {
        this.id = id;
        this.from = from;
        this.subject = subject;
        this.snippet = snippet;
        this.category = category;
    }

    public String getId() {
        return id;
    }

    public String getFrom() {
        return from;
    }

    public String getSubject() {
        return subject;
    }

    public String getSnippet() {
        return snippet;
    }

    public String getCategory() {
        return category;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setSnippet(String snippet) {
        this.snippet = snippet;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
