package org.skypro.examQuestion.ExamQuestion.controller;

import org.skypro.examQuestion.ExamQuestion.model.Question;
import org.skypro.examQuestion.ExamQuestion.service.JavaQuestionService;
import org.skypro.examQuestion.ExamQuestion.service.QuestionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/examQuestion/java")

public class JavaQuestionController {

    private final QuestionService javaService;

    public JavaQuestionController(JavaQuestionService javaService) {
        this.javaService = javaService;
    }

    @PostMapping("/add")
    public void addQuestion(@RequestParam String question, @RequestParam String answer) {
        javaService.add(new Question(question, answer));
    }

    @DeleteMapping("/remove")
    public void removeQuestion(@RequestParam String question, @RequestParam String answer) {
        javaService.remove(new Question(question, answer));
    }

    @GetMapping
    public List<Question> getAllQuestions() {
        return javaService.getAll();
    }
}
