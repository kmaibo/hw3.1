package org.skypro.examQuestion.ExamQuestion.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.skypro.examQuestion.ExamQuestion.model.Question;
import org.skypro.examQuestion.ExamQuestion.repository.InMemoryQuestionRepository;
import org.skypro.examQuestion.ExamQuestion.repository.QuestionRepository;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Random;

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
        assertEquals(2, questions.size());
    }

    @Test
    void testRemove() {
        service.remove(new Question("Q1", "A1"));
        assertEquals(1, service.getAll().size());
    }

    @Test
    void testGetRandomQuestion() {
        Question random = service.getRandomQuestion();
        assertNotNull(random);
        assertTrue(service.getAll().contains(random));
    }
}
