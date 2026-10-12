package com.example.lumini.point.controllers.pointLesson.dtos;

import com.example.lumini.point.domains.PointLesson;

import java.time.LocalDateTime;

public record CompletePointLessonResponse(Long id,
                                          Long lessonId,
                                          Long userId,
                                          String status,
                                          LocalDateTime createdAt,
                                          LocalDateTime updatedAt) {

    public static CompletePointLessonResponse fromDomain(final PointLesson pointLesson) {
        return new CompletePointLessonResponse(pointLesson.getId(),
                pointLesson.getLessonId(),
                pointLesson.getUserId(),
                pointLesson.getStatus().name(),
                pointLesson.getCreatedAt(),
                pointLesson.getUpdatedAt());
    }
}
