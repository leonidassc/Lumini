package com.example.lumini.reward.clients.dtos;

import java.time.LocalDateTime;

public record GetPointByUserIdResponse(Long id,
                                       Long userId,
                                       Integer total,
                                       LocalDateTime createdAt,
                                       LocalDateTime updatedAt) {
}
