package com.examinationsystem.dto;

public class ExamRequestDTO {
    private int examType;
    private int examTime;
    private int questionNumbers;

    // Constructors
    public ExamRequestDTO() {}

    public ExamRequestDTO(int examType, int examTime, int questionNumbers) {
        this.examType = examType;
        this.examTime = examTime;
        this.questionNumbers = questionNumbers;
    }

    // Getters and Setters
    public int getExamType() { return examType; }
    public void setExamType(int examType) { this.examType = examType; }
    public int getExamTime() { return examTime; }
    public void setExamTime(int examTime) { this.examTime = examTime; }
    public int getQuestionNumbers() { return questionNumbers; }
    public void setQuestionNumbers(int questionNumbers) { this.questionNumbers = questionNumbers; }
}