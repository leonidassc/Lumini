package com.example.lumini.point.domains;

import com.example.lumini.point.domains.enums.PointLessonStatus;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class PointLesson {
    private Long id;
    private Long lessonId;
    private Long userId;
    private PointLessonStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public void markStarted() {
        this.status = PointLessonStatus.STARTED;
        this.updatedAt = LocalDateTime.now();
    }

    public PointLesson markCompleted() {
        this.status = PointLessonStatus.COMPLETED;
        this.updatedAt = LocalDateTime.now();
        return this;
    }
}
