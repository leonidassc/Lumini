package com.example.lumini.point.domains;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class Point {
    private Long id;
    private Long userId;
    private Integer total;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private final Integer MIN_POINT = 1;

    public void earn() {
        this.total += MIN_POINT;
        this.updatedAt = LocalDateTime.now();
    }

    public void start() {
        this.total = MIN_POINT;
    }
}
