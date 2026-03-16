package com.example.quiz.service;

import com.example.quiz.DTO.GetResultResponse;
import com.example.quiz.DTO.UserRegisterResponse;
import com.example.quiz.model.User;
import com.example.quiz.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;

    // check if the name user has passed for register himself/herself is already existing or not
    public UserRegisterResponse registerUser(User user) {
        String res = userRepository.checkUserExist(user.getName());

        if (res == null) {
            userRepository.save(user);
            return new UserRegisterResponse(HttpStatus.OK, user.getName() + " registered successfully");
        } else {
            return new UserRegisterResponse(HttpStatus.OK, "User already exists, register with other name");
        }
    }

    // check if user has registered himself/herself or not before fetching question
    public boolean isValidUser(String name) {
        return userRepository.existsById(name);
    }

    public void updateResult(String userName) {
        User user = userRepository.findById(userName).orElseThrow();
        user.setResult(user.getResult() + 1);
        userRepository.save(user);
    }

    public void updateAttempted(String userName) {
        User user = userRepository.findById(userName).orElseThrow();
        user.setAttempted(user.getAttempted() + 1);
        userRepository.save(user);
    }

    public GetResultResponse getResult(String userName) {
        User user = userRepository.findById(userName).orElseThrow();

        // User can not see result until all questions are not attempted.
        if (user.getAttempted() < 5) {
            return new GetResultResponse(HttpStatus.OK, "Finish your quiz first");
        }
        return new GetResultResponse(HttpStatus.OK, "Correct: " + user.getResult() + ", Incorrect: " + (5 - user.getResult()));
    }

    public int getAttempted(String userName) {
        return userRepository.findById(userName).orElseThrow().getAttempted();
    }
}
