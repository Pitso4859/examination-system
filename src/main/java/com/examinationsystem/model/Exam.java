package com.examinationsystem.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "exams")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "exam_type")
public abstract class Exam {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int time;
    private int questionsNumber;

    @OneToMany(mappedBy = "exam", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Question> questions;

    // Constructors
    public Exam() {}

    public Exam(int time, int questionsNumber, List<Question> questions) {
        this.time = time;
        this.questionsNumber = questionsNumber;
        this.questions = questions;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public int getTime() { return time; }
    public void setTime(int time) { this.time = time; }
    public int getQuestionsNumber() { return questionsNumber; }
    public void setQuestionsNumber(int questionsNumber) { this.questionsNumber = questionsNumber; }
    public List<Question> getQuestions() { return questions; }
    public void setQuestions(List<Question> questions) { this.questions = questions; }
}