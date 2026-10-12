package com.example.lumini.point.controllers.advice;

import com.example.lumini.point.controllers.advice.dtos.ExceptionResponse;
import com.example.lumini.point.usecases.exceptions.LessonNotFoundException;
import com.example.lumini.point.usecases.exceptions.PointLessonNotFoundException;
import com.example.lumini.point.usecases.exceptions.PointNotFoundException;
import com.example.lumini.point.usecases.exceptions.UserNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class PointControllerExceptionHandler {

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(LessonNotFoundException.class)
    public ResponseEntity<ExceptionResponse> handleLessonNotFound(HttpServletRequest req, Exception ex) {
        final var response = new ExceptionResponse(ex.getMessage(), ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
               .body(response);
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(PointNotFoundException.class)
    public ResponseEntity<ExceptionResponse> handlePointNotFound(HttpServletRequest req, Exception ex) {
        final var response = new ExceptionResponse(ex.getMessage(), ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(response);
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ExceptionResponse> handleUserNotFound(HttpServletRequest req, Exception ex) {
        final var response = new ExceptionResponse(ex.getMessage(), ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(response);
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(PointLessonNotFoundException.class)
    public ResponseEntity<ExceptionResponse> handlePointLessonNotFound(HttpServletRequest req, Exception ex) {
        final var response = new ExceptionResponse(ex.getMessage(), ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(response);
    }
}
