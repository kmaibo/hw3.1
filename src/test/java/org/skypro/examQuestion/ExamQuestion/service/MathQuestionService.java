package org.skypro.examQuestion.ExamQuestion.service;

import org.skypro.examQuestion.ExamQuestion.model.Question;
import org.skypro.examQuestion.ExamQuestion.repository.QuestionRepository;

import java.util.List;
import java.util.Random;

public class MathQuestionService implements QuestionService {

    private final QuestionRepository repository;
    private final Random random = new Random();

    public MathQuestionService(QuestionRepository repository) {
        this.repository = repository;
    }

    @Override
    public void add(Question question) {
        repository.add(question);
    }

    @Override
    public void remove(Question question) {
        repository.remove(question);
    }

    @Override
    public List<Question> getAll() {
        return repository.getAll();
    }

    @Override
    public Question getRandomQuestion() {
        List<Question> all = repository.getAll();
        if (all.isEmpty()) {
            throw new IllegalStateException("No Math questions available");
        }
        int index = random.nextInt(all.size());
        return all.get(index);
    }
}
