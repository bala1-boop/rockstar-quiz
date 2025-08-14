package com.example.rockstarquiz.model;

import java.util.Map;

public class Question {
    private int id;
    private String text;
    private Map<String, String> options; // keys: A,B,C,D
    private String answer; // correct option letter

    public Question() {}

    public Question(int id, String text, Map<String,String> options, String answer) {
        this.id = id;
        this.text = text;
        this.options = options;
        this.answer = answer;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public Map<String, String> getOptions() { return options; }
    public void setOptions(Map<String, String> options) { this.options = options; }

    public String getAnswer() { return answer; }
    public void setAnswer(String answer) { this.answer = answer; }
}
