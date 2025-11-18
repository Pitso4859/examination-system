package com.examinationsystem.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "questions")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "question_type")
public abstract class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String header;
    private String body;
    private float mark;

    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Answer> answersList;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "right_answer_id")
    private Answer rightAnswer;

    @ManyToOne
    @JoinColumn(name = "exam_id")
    private Exam exam;

    // Constructors
    public Question() {}

    public Question(String header, String body, float mark, List<Answer> answersList, Answer rightAnswer) {
        this.header = header;
        this.body = body;
        this.mark = mark;
        this.answersList = answersList;
        this.rightAnswer = rightAnswer;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getHeader() { return header; }
    public void setHeader(String header) { this.header = header; }
    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }
    public float getMark() { return mark; }
    public void setMark(float mark) { this.mark = mark; }
    public List<Answer> getAnswersList() { return answersList; }
    public void setAnswersList(List<Answer> answersList) { this.answersList = answersList; }
    public Answer getRightAnswer() { return rightAnswer; }
    public void setRightAnswer(Answer rightAnswer) { this.rightAnswer = rightAnswer; }
    public Exam getExam() { return exam; }
    public void setExam(Exam exam) { this.exam = exam; }
}