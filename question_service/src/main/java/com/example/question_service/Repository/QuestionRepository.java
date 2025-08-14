package com.example.question_service.Repository;

import com.example.question_service.Model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

import static org.hibernate.annotations.UuidGenerator.Style.RANDOM;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Integer> {

    List<Question> findByCategory(String category);

   @Query (
           value = "SELECT q.id FROM question q WHERE q.category = :category ORDER BY RANDOM() LIMIT :numQ",
           nativeQuery = true

   )
    List<Integer> findRandomQuestionsByCategory(String category , int numQ);
}
