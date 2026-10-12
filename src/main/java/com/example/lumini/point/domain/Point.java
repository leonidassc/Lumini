package com.example.lumini.point.domain;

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
    private final Integer FIRST_LEVEL_POINT = 10;

    public void earn() {
        this.total += MIN_POINT;
        this.updatedAt = LocalDateTime.now();
    }

    public void start() {
        this.total = MIN_POINT;
    }

    public Boolean hasReachingFirstLevel() {
        return FIRST_LEVEL_POINT.equals(this.total);
    }
}
