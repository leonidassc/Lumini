package com.example.lumini.point.controllers.pointLesson.dtos;

import com.example.lumini.point.domains.PointLesson;

import java.time.LocalDateTime;

public record StartPointLessonResponse(Long id, Long lessonId, Long userId, String status, LocalDateTime createdAt) {

    public static StartPointLessonResponse fromDomain(final PointLesson pointLesson) {
        return new StartPointLessonResponse(pointLesson.getId(),
                pointLesson.getLessonId(),
                pointLesson.getUserId(),
                pointLesson.getStatus().name(),
                pointLesson.getCreatedAt());
    }
}
