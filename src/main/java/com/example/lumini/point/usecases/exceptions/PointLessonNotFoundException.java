package com.example.lumini.point.usecases.exceptions;

public class PointLessonNotFoundException extends RuntimeException {
    private static final String MSG = "Point Lesson with id=%s not found";

    public PointLessonNotFoundException(final Long id) {
        super(String.format(MSG, id));
    }
}
