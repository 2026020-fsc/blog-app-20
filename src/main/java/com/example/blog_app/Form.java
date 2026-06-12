package com.example.blog_app;

public class Form {
    private String title;
    private String sentence;
    private Long id;

    public Form(String title, String sentence, Long id) {
        this.title = title;
        this.sentence = sentence;
        this.id = id;
    }

    public String getSentence() {
        return sentence;
    }

    public void setSentence(String sentence) {
        this.sentence = sentence;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
