package com.example.lumini.user.controllers.dtos;

import com.example.lumini.user.domains.User;

public record CreateUserRequest(String name) {

    public User toDomain() {
        return User.builder()
                .name(name)
                .build();
    }

}
