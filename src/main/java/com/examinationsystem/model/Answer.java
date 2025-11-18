package com.examinationsystem.model;

import jakarta.persistence.*;

@Entity
@Table(name = "answers")
public class Answer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int answerId;
    private String answerText;

    @ManyToOne
    @JoinColumn(name = "question_id")
    private Question question;

    // Constructors
    public Answer() {}

    public Answer(int answerId) {
        this.answerId = answerId;
    }

    public Answer(int answerId, String answerText) {
        this.answerId = answerId;
        this.answerText = answerText;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public int getAnswerId() { return answerId; }
    public void setAnswerId(int answerId) { this.answerId = answerId; }
    public String getAnswerText() { return answerText; }
    public void setAnswerText(String answerText) { this.answerText = answerText; }
    public Question getQuestion() { return question; }
    public void setQuestion(Question question) { this.question = question; }

    @Override
    public String toString() {
        return answerId + "- " + (answerText != null ? answerText : "");
    }
}