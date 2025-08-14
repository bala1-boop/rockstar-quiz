package com.example.rockstarquiz.dto;

public class AnswerResponse {
    private boolean correct;
    private String correctOption;

    public AnswerResponse() {}

    public AnswerResponse(boolean correct, String correctOption) {
        this.correct = correct;
        this.correctOption = correctOption;
    }

    public boolean isCorrect() { return correct; }
    public void setCorrect(boolean correct) { this.correct = correct; }

    public String getCorrectOption() { return correctOption; }
    public void setCorrectOption(String correctOption) { this.correctOption = correctOption; }
}
