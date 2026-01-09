package org.skypro.examQuestion.ExamQuestion.repository;

import org.skypro.examQuestion.ExamQuestion.model.Question;

import java.util.List;

public interface QuestionRepository {
    void add(Question question);
    void remove(Question question);
    List<Question> getAll();
}
