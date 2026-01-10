package ExamQuestion.controller;

import ExamQuestion.model.Question;
import ExamQuestion.service.MathQuestionService;
import ExamQuestion.service.QuestionService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public class MathQuestionController {

    private final QuestionService mathService;

    public MathQuestionController(MathQuestionService mathService) {
        this.mathService = mathService;
    }

    @PostMapping("/add")
    public void addQuestion(@RequestParam String question, @RequestParam String answer) {
        mathService.add(new Question(question, answer));
    }

    @DeleteMapping("/remove")
    public void removeQuestion(@RequestParam String question, @RequestParam String answer) {
        mathService.remove(new Question(question, answer));
    }

    @GetMapping
    public List<Question> getAllQuestions() {
        return mathService.getAll();
    }
}