package com.examinationsystem.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import java.util.List;

@Entity
@DiscriminatorValue("MCQ")
public class MCQ extends Question {

    public MCQ() {}

    public MCQ(String header, String body, float mark, List<Answer> answersList, Answer rightAnswer) {
        super(header, body, mark, answersList, rightAnswer);
    }

    @Override
    public String toString() {
        return getBody() != null ? getBody() : "";
    }
}