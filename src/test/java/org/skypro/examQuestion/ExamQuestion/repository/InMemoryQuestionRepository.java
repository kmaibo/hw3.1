package org.skypro.examQuestion.ExamQuestion.repository;

import org.skypro.examQuestion.ExamQuestion.model.Question;

import java.util.ArrayList;
import java.util.List;

public class InMemoryQuestionRepository implements QuestionRepository{

    private final List<Question> questions = new ArrayList<>();

    @Override
    public void add(Question question) {
        if (!questions.contains(question)) {
            questions.add(question);
        }
    }

    @Override
    public void remove(Question question) {
        questions.remove(question);
    }

    @Override
    public List<Question> getAll() {
        return new ArrayList<>(questions);
    }
}
