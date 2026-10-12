package com.example.lumini.point.entities;

import com.example.lumini.point.domains.Point;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Builder
@Entity
@Table(name = "point")
@NoArgsConstructor
@AllArgsConstructor
public class PointEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private Integer total;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static PointEntity fromDomain(final Point point) {
        return PointEntity.builder()
                .id(point.getId())
                .userId(point.getUserId())
                .total(point.getTotal())
                .createdAt(point.getCreatedAt())
                .updatedAt(point.getUpdatedAt())
                .build();
    }

    public Point toDomain() {
        return Point.builder()
                .id(id)
                .userId(userId)
                .total(total)
                .createdAt(createdAt)
                .updatedAt(updatedAt)
                .build();
    }
}
