package com.example.lumini.lesson.domains;

import com.example.lumini.lesson.domains.enums.LessonStatus;
import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
public class Lesson {
    private Long id;
    private String description;
    private LessonStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public void markAsInactive() {
        this.status = LessonStatus.INACTIVE;
        this.updatedAt = LocalDateTime.now();
    }
}
