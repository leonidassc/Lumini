package com.example.lumini.lesson.controllers.dtos;

import com.example.lumini.lesson.domains.Lesson;

public record LessonResponse(Long id, String description, String status) {

    public static LessonResponse fromDomain(final Lesson lesson) {
        return new LessonResponse(lesson.getId(), lesson.getDescription(), lesson.getStatus().name());
    }
}
