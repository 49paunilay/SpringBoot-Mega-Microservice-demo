package com.quizapp.Quiz.service;

import com.quizapp.Quiz.entity.Question;
import com.quizapp.Quiz.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    private final QuestionRepository repository;

    @Autowired
    QuestionService(QuestionRepository questionRepository){
        this.repository = questionRepository;
    }

    public ResponseEntity<List<Question>> getAllQuestions(){
        try{
            return new ResponseEntity<>(repository.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<String>> getAllCategories() {
        try{
            List<Question> questions = repository.findAll();
            List<String> categories = new ArrayList<>();

            for (Question question:questions){
                categories.add(question.getCategory());
            }
            return new ResponseEntity<>(categories,HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
    }

    public List<Question> getQuestionByCategory(String category) {
        return repository.findByCategoryIgnoreCase(category);
    }

    public ResponseEntity<String> add(Question question) {
        try{
            repository.save(question);
            return new ResponseEntity<>("success",HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>("Failed to create",HttpStatus.BAD_REQUEST);
    }
}
