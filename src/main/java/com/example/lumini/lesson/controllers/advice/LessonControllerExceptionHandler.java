package com.example.lumini.lesson.controllers.advice;

import com.example.lumini.lesson.controllers.advice.dtos.ExceptionResponse;
import com.example.lumini.lesson.usecases.exceptions.LessonNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class LessonControllerExceptionHandler {

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(LessonNotFoundException.class)
    public ResponseEntity<ExceptionResponse> handleNotFound(HttpServletRequest req, Exception ex) {
        final var response = new ExceptionResponse(ex.getMessage(), ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
               .body(response);
    }
}
