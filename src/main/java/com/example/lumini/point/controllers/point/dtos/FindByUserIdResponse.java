package com.example.lumini.point.controllers.point.dtos;

import com.example.lumini.point.domains.Point;

import java.time.LocalDateTime;

public record FindByUserIdResponse(
        Long id,
        Long userId,
        Integer total,
        LocalDateTime createdAt,
        LocalDateTime updatedAt) {

    public static FindByUserIdResponse fromDomain(final Point point) {
        return new FindByUserIdResponse(
                point.getId(), point.getUserId(), point.getTotal(), point.getCreatedAt(), point.getUpdatedAt());
    }
}
