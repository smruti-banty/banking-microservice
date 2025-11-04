package com.mobank.accounts.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.HashMap;
import java.util.StringJoiner;
import java.util.stream.Collectors;

@RestControllerAdvice
public class HandleException {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail problemDetail(MethodArgumentNotValidException e) {
        var errors = new StringJoiner(", ");

        e.getBindingResult().getAllErrors().forEach(error -> {
            var message = error.getDefaultMessage();
            errors.add(message);
        });

        var problemDetail = ProblemDetail.forStatus(422);
        problemDetail.setTitle("Validation failed");
        problemDetail.setDetail(errors.toString());

        return problemDetail;
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ProblemDetail problemDetail(NoResourceFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatusCode.valueOf(404), e.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail problemDetail(Exception e) {
        return ProblemDetail.forStatusAndDetail(HttpStatusCode.valueOf(400), e.getMessage());
    }
}
