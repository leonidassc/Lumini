package com.example.lumini.lesson.usecases.exceptions;

public class LessonNotFoundException extends RuntimeException {

    private static final String MSG = "Lesson with id=%s not found";

    public LessonNotFoundException(final Long id) {
        super(String.format(MSG, id));
    }
}
