package com.example.lumini.point.entities;

import com.example.lumini.point.domains.PointLesson;
import com.example.lumini.point.domains.enums.PointLessonStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Builder
@Entity
@Table(name = "point_lesson")
@NoArgsConstructor
@AllArgsConstructor
public class PointLessonEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long lessonId;
    private Long userId;
    private String status;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static PointLessonEntity fromDomain(final PointLesson pointLesson) {
        return PointLessonEntity.builder()
                .id(pointLesson.getId())
                .lessonId(pointLesson.getLessonId())
                .userId(pointLesson.getUserId())
                .status(pointLesson.getStatus().name())
                .createdAt(pointLesson.getCreatedAt())
                .updatedAt(pointLesson.getUpdatedAt())
                .build();
    }

    public PointLesson toDomain() {
        return PointLesson.builder()
                .id(id)
                .lessonId(lessonId)
                .userId(userId)
                .status(PointLessonStatus.valueOf(status))
                .createdAt(createdAt)
                .updatedAt(updatedAt)
                .build();
    }
}
