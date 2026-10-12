package com.example.lumini.user.controllers.dtos;

import com.example.lumini.user.domains.User;

import java.time.LocalDateTime;

public record GetUserResponse(Long id, String name, LocalDateTime createdAt, LocalDateTime updatedAt) {

    public static GetUserResponse fromDomain(final User user) {
        return new GetUserResponse(user.getId(), user.getName(), user.getCreatedAt(), user.getUpdatedAt());
    }
}
