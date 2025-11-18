package com.examinationsystem.controller;

import com.examinationsystem.model.*;
import com.examinationsystem.dto.*;
import com.examinationsystem.service.ExamService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/exam")
public class ExamController {

    private final ExamService examService;
    private Exam currentExam;
    private List<Integer> userAnswers;

    public ExamController(ExamService examService) {
        this.examService = examService;
    }

    @GetMapping("/setup")
    public String showExamSetupForm(Model model) {
        model.addAttribute("examRequest", new ExamRequestDTO());
        return "exam-setup";
    }

    @PostMapping("/setup")
    public String processExamSetup(@ModelAttribute ExamRequestDTO examRequest, Model model) {
        model.addAttribute("examRequest", examRequest);
        model.addAttribute("questionDTO", new QuestionDTO());
        return "question-setup";
    }

    @PostMapping("/create")
    public String createExam(@ModelAttribute ExamRequestDTO examRequest,
                             @RequestParam List<String> questionBodies,
                             @RequestParam List<Integer> questionMarks,
                             @RequestParam List<Integer> questionTypes,
                             @RequestParam List<Integer> rightAnswerIds,
                             @RequestParam(required = false) List<String> choice1,
                             @RequestParam(required = false) List<String> choice2,
                             @RequestParam(required = false) List<String> choice3,
                             Model model) {

        List<QuestionDTO> questionDTOs = new ArrayList<>();

        for (int i = 0; i < examRequest.getQuestionNumbers(); i++) {
            QuestionDTO dto = new QuestionDTO();
            dto.setQuestionBody(questionBodies.get(i));
            dto.setQuestionMark(questionMarks.get(i));
            dto.setQuestionType(questionTypes.get(i));
            dto.setRightAnswerId(rightAnswerIds.get(i));

            if (questionTypes.get(i) == 1 && choice1 != null && choice2 != null && choice3 != null) {
                dto.setChoices(List.of(choice1.get(i), choice2.get(i), choice3.get(i)));
            }

            questionDTOs.add(dto);
        }

        this.currentExam = examService.createExam(
                examRequest.getExamType(),
                examRequest.getExamTime(),
                examRequest.getQuestionNumbers(),
                questionDTOs
        );

        this.userAnswers = new ArrayList<>();

        return "redirect:/exam/take";
    }

    @GetMapping("/take")
    public String takeExam(Model model) {
        if (currentExam == null) {
            return "redirect:/exam/setup";
        }

        model.addAttribute("exam", currentExam);
        model.addAttribute("currentQuestionIndex", userAnswers.size());

        if (userAnswers.size() < currentExam.getQuestions().size()) {
            model.addAttribute("currentQuestion", currentExam.getQuestions().get(userAnswers.size()));
        }

        return "take-exam";
    }

    @PostMapping("/answer")
    public String submitAnswer(@RequestParam int answerId) {
        if (currentExam != null && userAnswers.size() < currentExam.getQuestions().size()) {
            userAnswers.add(answerId);
        }

        if (userAnswers.size() >= currentExam.getQuestions().size()) {
            return "redirect:/exam/results";
        }

        return "redirect:/exam/take";
    }

    @GetMapping("/results")
    public String showResults(Model model) {
        if (currentExam == null || userAnswers == null) {
            return "redirect:/exam/setup";
        }

        float grade = examService.calculateGrade(currentExam, userAnswers);
        int totalQuestions = currentExam.getQuestions().size();

        model.addAttribute("exam", currentExam);
        model.addAttribute("userAnswers", userAnswers);
        model.addAttribute("grade", grade);
        model.addAttribute("totalQuestions", totalQuestions);

        return "exam-results";
    }
}