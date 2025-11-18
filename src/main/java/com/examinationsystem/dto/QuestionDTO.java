package com.examinationsystem.dto;

import java.util.List;

public class QuestionDTO {
    private String questionBody;
    private int questionMark;
    private List<String> choices;
    private int rightAnswerId;
    private int questionType; // 1 for MCQ, 2 for TFQ

    // Constructors
    public QuestionDTO() {}

    // Getters and Setters
    public String getQuestionBody() { return questionBody; }
    public void setQuestionBody(String questionBody) { this.questionBody = questionBody; }
    public int getQuestionMark() { return questionMark; }
    public void setQuestionMark(int questionMark) { this.questionMark = questionMark; }
    public List<String> getChoices() { return choices; }
    public void setChoices(List<String> choices) { this.choices = choices; }
    public int getRightAnswerId() { return rightAnswerId; }
    public void setRightAnswerId(int rightAnswerId) { this.rightAnswerId = rightAnswerId; }
    public int getQuestionType() { return questionType; }
    public void setQuestionType(int questionType) { this.questionType = questionType; }
}