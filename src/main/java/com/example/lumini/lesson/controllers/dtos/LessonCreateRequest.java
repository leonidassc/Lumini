package com.example.lumini.lesson.controllers.dtos;

import com.example.lumini.lesson.domains.Lesson;
import com.example.lumini.lesson.domains.enums.LessonStatus;

public record LessonCreateRequest(String description, String status) {

    public Lesson toDomain() {
        return Lesson.builder()
                .description(description)
                .status(LessonStatus.valueOf(status))
                .build()
;    }
}
