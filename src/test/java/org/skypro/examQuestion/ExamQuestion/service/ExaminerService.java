package org.skypro.examQuestion.ExamQuestion.service;

import org.skypro.examQuestion.ExamQuestion.model.Question;

import java.util.List;

public interface ExaminerService {
    List<Question> getQuestion(int amount);

    List<Question> getQuestions(int amount);
}
