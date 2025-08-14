package com.example.rockstarquiz.dto;

public class AnswerRequest {
    private int questionId;
    private String selected; // A/B/C/D

    public AnswerRequest() {}

    public AnswerRequest(int questionId, String selected) {
        this.questionId = questionId;
        this.selected = selected;
    }

    public int getQuestionId() { return questionId; }
    public void setQuestionId(int questionId) { this.questionId = questionId; }

    public String getSelected() { return selected; }
    public void setSelected(String selected) { this.selected = selected; }
}
