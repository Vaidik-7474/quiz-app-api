package com.example.quiz.controller;

import com.example.quiz.DTO.GetQuestionResponse;
import com.example.quiz.DTO.SubmitAnswerRequest;
import com.example.quiz.DTO.SubmitAnswerResponse;
import com.example.quiz.service.QuestionsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    QuestionsService questionsService;

    @GetMapping("get-question/{userName}")
    public GetQuestionResponse getQuestion(@PathVariable String userName) {
        return questionsService.getQuestion(userName);
    }

    @PutMapping("submit-answer")
    public SubmitAnswerResponse submitAnswer(@RequestBody SubmitAnswerRequest answerRequest) {
        return questionsService.submitAnswer(answerRequest);
    }
}
