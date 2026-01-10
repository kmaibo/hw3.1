package ExamQuestion.service;

import ExamQuestion.model.Question;

import java.util.List;

public interface QuestionService {
    void add(Question question);

    void remove(Question question);

    List<Question> getAll();

    Question getRandomQuestion();
}