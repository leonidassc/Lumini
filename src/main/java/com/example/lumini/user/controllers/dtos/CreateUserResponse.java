package com.example.lumini.user.controllers.dtos;

import com.example.lumini.user.domains.User;

import java.time.LocalDateTime;

public record CreateUserResponse(Long id, String name, LocalDateTime createdAt, LocalDateTime updatedAt) {

    public static CreateUserResponse fromDomain(final User user) {
        return new CreateUserResponse(user.getId(), user.getName(), user.getCreatedAt(), user.getUpdatedAt());
    }
}
