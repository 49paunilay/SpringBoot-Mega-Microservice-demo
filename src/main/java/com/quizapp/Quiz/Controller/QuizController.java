package com.quizapp.Quiz.Controller;

import com.quizapp.Quiz.Wrapper.AnswerWrapper;
import com.quizapp.Quiz.Wrapper.QuestionWrapper;
import com.quizapp.Quiz.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {
    private final QuizService quizService;

    @Autowired
    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    @PostMapping("/create")
    public ResponseEntity<String> createQuiz(@RequestParam String category, @RequestParam int noOfQuestions, @RequestParam String title){
        return quizService.create(category,noOfQuestions,title);
    }

    @GetMapping("/questions/{quizId}")
    public ResponseEntity<List<QuestionWrapper>> getQuizes(@PathVariable Integer quizId){
        return quizService.getQuizQuestions(quizId);
    }

    @PostMapping("/submit/{quizId}")
    public ResponseEntity<Integer> submit(@PathVariable Integer quizId,@RequestBody List<AnswerWrapper> submittedAnswers){
        return quizService.calculateScore(quizId,submittedAnswers);
    }
}
