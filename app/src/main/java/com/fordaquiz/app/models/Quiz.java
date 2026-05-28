package com.fordaquiz.app.models;

public class Quiz {
    private int id;
    private String title;
    private String subject;
    private String description;
    private int timeLimit; // seconds per question

    public Quiz(int id, String title, String subject, String description, int timeLimit) {
        this.id = id;
        this.title = title;
        this.subject = subject;
        this.description = description;
        this.timeLimit = timeLimit;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getSubject() { return subject; }
    public String getDescription() { return description; }
    public int getTimeLimit() { return timeLimit; }
}
