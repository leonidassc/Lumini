package com.example.lumini.lesson.domains;

import com.example.lumini.lesson.domains.enums.LessonStatus;
import lombok.*;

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

    public Lesson(final String description, final LessonStatus status) {
        this(null, description, status, null, null);
    }

    public void markAsDone() {
        this.status = LessonStatus.DONE;
        this.updatedAt = LocalDateTime.now();
    }

    public void markAsInactive() {
        this.status = LessonStatus.INACTIVE;
        this.updatedAt = LocalDateTime.now();
    }
}
