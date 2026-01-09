package org.skypro.examQuestion.ExamQuestion.service;

import org.skypro.examQuestion.ExamQuestion.model.Question;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class ExaminerServiceImpl implements ExaminerService{

    private final List<QuestionService> services;

    public ExaminerServiceImpl(JavaQuestionService javaService,
                               MathQuestionService mathService) {
        this.services = List.of(javaService, mathService);
    }

    @Override
    public List<Question> getQuestion(int amount) {
        return List.of();
    }

    @Override
    public List<Question> getQuestions(int amount) {
        Set<Question> result = new HashSet<>();
        int totalQuestions = services.stream().mapToInt(s -> s.getAll().size()).sum();

        if (amount > totalQuestions) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Requested amount exceeds available questions");
        }

        while (result.size() < amount) {
            for (QuestionService service : services) {
                if (result.size() < amount && !service.getAll().isEmpty()) {
                    result.add(service.getRandomQuestion());
                }
            }
        }

        return List.copyOf(result);
    }
}
