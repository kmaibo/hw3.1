package org.skypro.examQuestion.ExamQuestion.service;

import org.skypro.examQuestion.ExamQuestion.model.Question;

import java.util.List;

public interface QuestionService {
    void add(Question question);

    void remove(Question question);

    List<Question> getAll();

    Question getRandomQuestion();
}
