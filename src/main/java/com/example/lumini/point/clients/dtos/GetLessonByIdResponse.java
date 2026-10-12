package com.example.lumini.point.clients.dtos;

import java.time.LocalDateTime;

public record GetLessonByIdResponse(Long id,
                                    String description,
                                    String status,
                                    LocalDateTime createdAt,
                                    LocalDateTime updatedAt) {
}
