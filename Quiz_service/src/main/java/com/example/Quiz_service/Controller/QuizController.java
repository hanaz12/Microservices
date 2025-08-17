package com.example.Quiz_service.Controller;

import com.example.Quiz_service.Model.QuestionWrapper;
import com.example.Quiz_service.Model.QuizDTO;
import com.example.Quiz_service.Model.Response;
import com.example.Quiz_service.Service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    QuizService quizService;

    @PostMapping("create")
    public ResponseEntity<String> createQuiz(@RequestBody QuizDTO QuizDTO){
        return quizService.createQuiz(QuizDTO.getCategoryName(), QuizDTO.getNumQuestions(), QuizDTO.getTitle());
    }

    @PostMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(@PathVariable Integer id){
        return quizService.getQuizQuestions(id);
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id, @RequestBody List<Response> responses){
        return quizService.calculateResult(id, responses);
    }


}