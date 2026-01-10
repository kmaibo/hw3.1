package ExamQuestion.repository;

import ExamQuestion.model.Question;

import java.util.List;

public interface QuestionRepository {
    void add(Question question);
    void remove(Question question);
    List<Question> getAll();
}