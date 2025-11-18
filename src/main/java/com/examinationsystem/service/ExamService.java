package com.examinationsystem.service;

import com.examinationsystem.model.*;
import com.examinationsystem.dto.QuestionDTO;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ExamService {

    public Exam createExam(int examType, int examTime, int questionNumbers, List<QuestionDTO> questionDTOs) {
        List<Question> questions = new ArrayList<>();

        for (int i = 0; i < questionNumbers && i < questionDTOs.size(); i++) {
            QuestionDTO dto = questionDTOs.get(i);

            if (examType == 1) { // Practical Exam
                questions.add(createMCQ(dto));
            } else if (examType == 2) { // Final Exam
                if (dto.getQuestionType() == 1) {
                    questions.add(createMCQ(dto));
                } else {
                    questions.add(createTrueFalseQuestion(dto));
                }
            }
        }

        if (examType == 1) {
            return new PracticalExam(examTime, questionNumbers, questions);
        } else {
            return new FinalExam(examTime, questionNumbers, questions);
        }
    }

    private MCQ createMCQ(QuestionDTO dto) {
        List<Answer> answers = new ArrayList<>();

        if (dto.getChoices() != null && dto.getChoices().size() >= 3) {
            answers.add(new Answer(1, dto.getChoices().get(0)));
            answers.add(new Answer(2, dto.getChoices().get(1)));
            answers.add(new Answer(3, dto.getChoices().get(2)));
        }

        // Get the right answer text from choices
        String rightAnswerText = "Correct Answer";
        if (dto.getChoices() != null && dto.getRightAnswerId() >= 1 && dto.getRightAnswerId() <= dto.getChoices().size()) {
            rightAnswerText = dto.getChoices().get(dto.getRightAnswerId() - 1);
        }

        Answer rightAnswer = new Answer(dto.getRightAnswerId(), rightAnswerText);
        MCQ mcq = new MCQ("MCQ Question", dto.getQuestionBody(), dto.getQuestionMark(), answers, rightAnswer);

        // Set the question reference in answers
        for (Answer answer : answers) {
            answer.setQuestion(mcq);
        }

        return mcq;
    }

    private TFQ createTrueFalseQuestion(QuestionDTO dto) {
        // For True/False questions
        String rightAnswerText = dto.getRightAnswerId() == 1 ? "True" : "False";
        Answer rightAnswer = new Answer(dto.getRightAnswerId(), rightAnswerText);

        List<Answer> answers = List.of(new Answer(1, "True"), new Answer(2, "False"));

        TFQ tfq = new TFQ("True or False Question", dto.getQuestionBody(), dto.getQuestionMark(), rightAnswer);
        tfq.setAnswersList(answers);

        // Set the question reference in answers
        for (Answer answer : answers) {
            answer.setQuestion(tfq);
        }

        return tfq;
    }

    public float calculateGrade(Exam exam, List<Integer> userAnswers) {
        float grade = 0;
        List<Question> questions = exam.getQuestions();

        for (int i = 0; i < questions.size() && i < userAnswers.size(); i++) {
            if (userAnswers.get(i) == questions.get(i).getRightAnswer().getAnswerId()) {
                grade++;
            }
        }

        return grade;
    }
}