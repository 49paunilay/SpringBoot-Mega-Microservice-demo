package com.quizapp.Quiz.repository;

import com.quizapp.Quiz.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question,Integer> {
    List<Question> findByCategoryIgnoreCase(String category);

    @Query(value = "SELECT * from question q where q.category=:category order by random() LIMIT :noOfQuestions",nativeQuery = true)
    List<Question> findRandomQuestionsByCategory(String category, int noOfQuestions);
}
