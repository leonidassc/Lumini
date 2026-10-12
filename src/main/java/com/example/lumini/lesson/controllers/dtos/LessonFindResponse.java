package com.example.lumini.lesson.controllers.dtos;

import com.example.lumini.lesson.domains.Lesson;

import java.time.LocalDateTime;

public record LessonFindResponse(Long id,
                                 String description,
                                 String status,
                                 LocalDateTime createdAt,
                                 LocalDateTime updatedAt) {

    public static LessonFindResponse fromDomain(final Lesson lesson) {
        return new LessonFindResponse
                (lesson.getId(), lesson.getDescription(), lesson.getStatus().name(), lesson.getCreatedAt(), lesson.getUpdatedAt());
    }
}
