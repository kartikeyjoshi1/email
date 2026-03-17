package com.email.writer.app;

public class EmailRequest {
    private String emailContent;
    private String tone;

    // Default constructor (needed for JSON mapping)
    public EmailRequest() {}

    // Getters
    public String getEmailContent() {
        return emailContent;
    }

    public String getTone() {
        return tone;
    }

    // Setters
    public void setEmailContent(String emailContent) {
        this.emailContent = emailContent;
    }

    public void setTone(String tone) {
        this.tone = tone;
    }
}
