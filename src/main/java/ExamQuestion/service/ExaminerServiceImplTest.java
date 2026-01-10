package ExamQuestion.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ExamQuestion.model.Question;
import ExamQuestion.repository.InMemoryQuestionRepository;
import ExamQuestion.repository.QuestionRepository;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ExaminerServiceImplTest {

    private ExaminerServiceImpl examinerService;
    private JavaQuestionService javaQuestionService;
    private MathQuestionService mathQuestionService;

    @BeforeEach
    void setUp() {
        QuestionRepository javaRepo = new InMemoryQuestionRepository();
        QuestionRepository mathRepo = new InMemoryQuestionRepository();
        javaQuestionService = new JavaQuestionService(javaRepo);
        mathQuestionService = new MathQuestionService(mathRepo);
        javaQuestionService.add(new Question("Q1", "A1"));
        javaQuestionService.add(new Question("Q2", "A2"));
        javaQuestionService.add(new Question("Q3", "A3"));
        examinerService = new ExaminerServiceImpl(javaQuestionService, mathQuestionService);
    }

    @Test
    void testGetQuestionsSuccess() {
        List<Question> questions = examinerService.getQuestion(2);
        Assertions.assertEquals(2, questions.size());
    }

    @Test
    void testGetQuestionsTooMany() {
        Assertions.assertThrows(ResponseStatusException.class, () -> examinerService.getQuestion(10));
    }
}