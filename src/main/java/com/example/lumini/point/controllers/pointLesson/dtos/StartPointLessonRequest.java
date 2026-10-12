package com.example.lumini.point.controllers.pointLesson.dtos;

import com.example.lumini.point.domains.PointLesson;
import com.fasterxml.jackson.annotation.JsonProperty;

public record StartPointLessonRequest(@JsonProperty("lesson_id") Long lessonId,
                                      @JsonProperty("user_id") Long userId) {

    public PointLesson toDomain() {
        return PointLesson.builder()
                .lessonId(lessonId)
                .userId(userId)
                .build();
    }
}
