package com.example.quiz.DTO;

import org.springframework.http.HttpStatus;

public class SubmitAnswerResponse {
    private HttpStatus status;
    private String message;

    public SubmitAnswerResponse(){}

    public SubmitAnswerResponse(HttpStatus status, String message) {
        this.status = status;
        this.message = message;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}
