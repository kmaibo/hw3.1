package ExamQuestion.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ExamQuestion.model.Question;
import ExamQuestion.repository.InMemoryQuestionRepository;
import ExamQuestion.repository.QuestionRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class JavaQuestionServiceTest {

    private JavaQuestionService service;

    @BeforeEach
    void setUp() {
        QuestionRepository repository = new InMemoryQuestionRepository();
        service = new JavaQuestionService(repository);
        service.add(new Question("Q1", "A1"));
        service.add(new Question("Q2", "A2"));
    }

    @Test
    void testAddAndGet() {
        List<Question> questions = service.getAll();
        Assertions.assertEquals(2, questions.size());
    }

    @Test
    void testRemove() {
        service.remove(new Question("Q1", "A1"));
        Assertions.assertEquals(1, service.getAll().size());
    }

    @Test
    void testGetRandomQuestion() {
        Question random = service.getRandomQuestion();
        Assertions.assertNotNull(random);
        Assertions.assertTrue(service.getAll().contains(random));
    }
}