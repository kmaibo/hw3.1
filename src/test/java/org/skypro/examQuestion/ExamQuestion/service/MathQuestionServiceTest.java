package org.skypro.examQuestion.ExamQuestion.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.skypro.examQuestion.ExamQuestion.model.Question;
import org.skypro.examQuestion.ExamQuestion.repository.InMemoryQuestionRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MathQuestionServiceTest {

        private MathQuestionService mathService;

        @BeforeEach
        void setUp() {
            mathService = new MathQuestionService(new InMemoryQuestionRepository());
            mathService.add(new Question("2+2", "4"));
            mathService.add(new Question("5*3", "15"));
        }

        @Test
        void testAddAndGetAll() {
            List<Question> questions = mathService.getAll();
            assertEquals(2, questions.size());
        }

        @Test
        void testRemove() {
            mathService.remove(new Question("2+2", "4"));
            assertEquals(1, mathService.getAll().size());
        }

        @Test
        void testGetRandomQuestion() {
            Question random = mathService.getRandomQuestion();
            assertNotNull(random);
            assertTrue(mathService.getAll().contains(random));
        }
    }
