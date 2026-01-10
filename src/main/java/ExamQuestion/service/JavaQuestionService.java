package ExamQuestion.service;

import ExamQuestion.model.Question;
import ExamQuestion.repository.QuestionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class JavaQuestionService implements QuestionService {

    private final QuestionRepository repository;
    private final Random random = new Random();

    public JavaQuestionService(QuestionRepository repository) {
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
            throw new IllegalStateException("No Java questions available");
        }
        int index = random.nextInt(all.size());
        return all.get(index);
    }
}