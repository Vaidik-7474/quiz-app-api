package com.example.quiz.service;

import com.example.quiz.DTO.GetQuestionResponse;
import com.example.quiz.DTO.SubmitAnswerRequest;
import com.example.quiz.DTO.SubmitAnswerResponse;
import com.example.quiz.model.Questions;
import com.example.quiz.model.UserQuestionsRecord;
import com.example.quiz.repository.QuestionsRepository;
import com.example.quiz.repository.UserQuestionsRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionsService {
    @Autowired
    QuestionsRepository questionsRepository;

    @Autowired
    UserQuestionsRepository userQuestionsRepository;

    @Autowired
    UserService userService;

    public void addQuestions(List<Questions> questionsList) {
        questionsRepository.saveAll(questionsList);
    }

    public GetQuestionResponse getQuestion(String userName) {

        if (!userService.isValidUser(userName)) {
            return new GetQuestionResponse(null, HttpStatus.OK, "Invalid username or user does not exists");
        }

        if (userService.getAttempted(userName) == 5) {
            return new GetQuestionResponse(null, HttpStatus.OK,
                    "You have attempted all questions, see your result at /user/{userName}/result");
        }

        Questions question = questionsRepository.findRandomUnattemptedQuestion(userName);

        //if (question == null) {
        //    return new GetQuestionResponse(null, HttpStatus.OK, "No more questions left");
        //}

        userQuestionsRepository.save(new UserQuestionsRecord(userName, question.getId(), false));
        userService.updateAttempted(userName);

        return new GetQuestionResponse(question, HttpStatus.OK, "Question fetched");
    }


    @Transactional
    public SubmitAnswerResponse submitAnswer(SubmitAnswerRequest answerRequest) {

        // Attempt lock (atomic validation)
        int updated = userQuestionsRepository.markAttempted(
                answerRequest.getUserName(),
                answerRequest.getqId()
        );

        if (updated == 0) {
            return new SubmitAnswerResponse(HttpStatus.OK,
                    "Invalid or already attempted question");
        }

        // Now safe to evaluate answer
        Questions question = questionsRepository
                .findById(answerRequest.getqId())
                .orElseThrow();

        if (question.getAnswer() == answerRequest.getAnswer()) {
            userService.updateResult(answerRequest.getUserName());
        }

        return new SubmitAnswerResponse(HttpStatus.OK, "Answer submitted");
    }

}
