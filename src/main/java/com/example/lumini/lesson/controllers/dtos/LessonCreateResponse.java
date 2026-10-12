package com.example.lumini.lesson.controllers.dtos;

import com.example.lumini.lesson.domains.Lesson;

public record LessonCreateResponse(Long id, String description, String status) {

    public static LessonCreateResponse fromDomain(final Lesson lesson) {
        return new LessonCreateResponse(lesson.getId(), lesson.getDescription(), lesson.getStatus().name());
    }
}
