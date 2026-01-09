package org.skypro.examQuestion.ExamQuestion.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.skypro.examQuestion.ExamQuestion.model.Question;
import org.skypro.examQuestion.ExamQuestion.repository.InMemoryQuestionRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class InMemoryQuestionRepositoryTest {

    private InMemoryQuestionRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryQuestionRepository();
    }

    @Test
    void testAddAndGetAll() {
        repository.add(new Question("Q1", "A1"));
        repository.add(new Question("Q2", "A2"));
        List<Question> questions = repository.getAll();
        assertEquals(2, questions.size());
    }

    @Test
    void testRemove() {
        Question q = new Question("Q1", "A1");
        repository.add(q);
        repository.remove(q);
        assertTrue(repository.getAll().isEmpty());
    }

    @Test
    void testAddDuplicate() {
        Question q = new Question("Q1", "A1");
        repository.add(q);
        repository.add(q);
        assertEquals(1, repository.getAll().size());
    }
}
