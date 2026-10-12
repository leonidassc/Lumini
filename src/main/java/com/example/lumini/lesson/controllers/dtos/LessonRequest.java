package com.example.lumini.lesson.controllers.dtos;

import com.example.lumini.lesson.domains.Lesson;
import com.example.lumini.lesson.domains.enums.LessonStatus;

public record LessonRequest(String description, String status) {

    public Lesson toDomain() {
        return new Lesson(description, LessonStatus.valueOf(status));
    }
}
