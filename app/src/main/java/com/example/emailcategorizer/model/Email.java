package com.example.emailcategorizer.model;

public class Email {
    private String id;
    private String from;
    private String subject;
    private String body;
    private String category;

    public String getId() { return id; }
    public String getFrom() { return from; }
    public String getSubject() { return subject; }
    public String getBody() { return body; }
    public String getCategory() { return category; }

    public void setId(String id) { this.id = id; }
    public void setFrom(String from) { this.from = from; }
    public void setSubject(String subject) { this.subject = subject; }
    public void setBody(String body) { this.body = body; }
    public void setCategory(String category) { this.category = category; }
}
