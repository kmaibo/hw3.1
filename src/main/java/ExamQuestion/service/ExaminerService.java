package ExamQuestion.service;

import ExamQuestion.model.Question;

import java.util.List;

public interface ExaminerService {
    List<Question> getQuestion(int amount);

    List<Question> getQuestions(int amount);
}