package com.example.lumini.point.clients.dtos;

import java.time.LocalDateTime;

public record GetUserByIdResponse(Long id, String name, LocalDateTime createdAt, LocalDateTime updatedAt) {
}
