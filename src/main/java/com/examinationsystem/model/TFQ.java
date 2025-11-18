package com.examinationsystem.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import java.util.List;

@Entity
@DiscriminatorValue("TFQ")
public class TFQ extends Question {

    public TFQ() {}

    public TFQ(String header, String body, float mark, Answer rightAnswer) {
        super(header, body, mark,
                List.of(new Answer(1, "True"), new Answer(2, "False")),
                rightAnswer);
    }

    @Override
    public String toString() {
        return getBody() != null ? getBody() : "";
    }
}