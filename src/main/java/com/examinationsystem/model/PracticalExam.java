package com.examinationsystem.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import java.util.List;

@Entity
@DiscriminatorValue("PRACTICAL")
public class PracticalExam extends Exam {

    public PracticalExam() {}

    public PracticalExam(int time, int questionsNumber, List<Question> questions) {
        super(time, questionsNumber, questions);
    }
}