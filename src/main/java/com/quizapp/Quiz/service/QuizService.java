package com.quizapp.Quiz.service;

import com.quizapp.Quiz.Wrapper.AnswerWrapper;
import com.quizapp.Quiz.Wrapper.QuestionWrapper;
import com.quizapp.Quiz.entity.Question;
import com.quizapp.Quiz.entity.Quiz;
import com.quizapp.Quiz.repository.QuestionRepository;
import com.quizapp.Quiz.repository.QuizRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {
    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;

    QuizService(QuizRepository quizRepository, QuestionRepository questionRepository){
        this.quizRepository = quizRepository;
        this.questionRepository = questionRepository;
    }


    public ResponseEntity<String> create(String category, int noOfQuestions, String title) {
        List<Question> questions = questionRepository.findRandomQuestionsByCategory(category,noOfQuestions);
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);
        quizRepository.save(quiz);
        return new ResponseEntity<>("success", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer quizId) {
        Optional<Quiz> quiz = quizRepository.findById(quizId);
        if(quiz.isPresent()){
            List<Question> questions = quiz.get().getQuestions();
            List<QuestionWrapper> questionWrappers = new ArrayList<>();
            for(Question q:questions){
                questionWrappers.add(new QuestionWrapper(q.getId(),q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4(),q.getQuestionTitle()));
            }
            return new ResponseEntity<>(questionWrappers,HttpStatus.OK);
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ResponseEntity<Integer> calculateScore(Integer quizId, List<AnswerWrapper> submittedAnswers) {
        Quiz quiz = quizRepository.findById(quizId).get();
        List<Question> questions = quiz.getQuestions();
        int count=0;
        for(AnswerWrapper answerWrapper:submittedAnswers){
            Question matchedQuestion = questions.stream().filter(q->q.getId()==answerWrapper.getId()).findFirst().orElse(null);
            if(matchedQuestion!=null){
                if(matchedQuestion.getRightAnswer().equals(answerWrapper.getResponse())){
                    count++;
                }
            }
        }
        return new ResponseEntity<>(count,HttpStatus.OK);
    }
}
