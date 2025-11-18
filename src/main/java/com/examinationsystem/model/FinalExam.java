package com.examinationsystem.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import java.util.List;

@Entity
@DiscriminatorValue("FINAL")
public class FinalExam extends Exam {

    public FinalExam() {}

    public FinalExam(int time, int questionsNumber, List<Question> questions) {
        super(time, questionsNumber, questions);
    }
}