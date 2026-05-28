package com.fordaquiz.app.models;

public class QuizResult {
    private int id;
    private int quizId;
    private String quizTitle;
    private String subject;
    private int score;
    private int total;
    private String date;
    private int durationSeconds;

    public QuizResult(int id, int quizId, String quizTitle, String subject,
                      int score, int total, String date, int durationSeconds) {
        this.id = id;
        this.quizId = quizId;
        this.quizTitle = quizTitle;
        this.subject = subject;
        this.score = score;
        this.total = total;
        this.date = date;
        this.durationSeconds = durationSeconds;
    }

    public int getId() { return id; }
    public int getQuizId() { return quizId; }
    public String getQuizTitle() { return quizTitle; }
    public String getSubject() { return subject; }
    public int getScore() { return score; }
    public int getTotal() { return total; }
    public String getDate() { return date; }
    public int getDurationSeconds() { return durationSeconds; }

    public int getPercentage() {
        if (total == 0) return 0;
        return (int) Math.round((double) score / total * 100);
    }

    public String getFormattedDuration() {
        int minutes = durationSeconds / 60;
        int seconds = durationSeconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }
}
