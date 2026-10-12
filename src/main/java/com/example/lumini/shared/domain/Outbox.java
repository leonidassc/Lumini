package com.example.lumini.shared.domain;

import com.example.lumini.shared.domain.enums.OutboxEvent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
@AllArgsConstructor
public class Outbox {
    private final Long id;
    private final OutboxEvent event;
    private final String payload;
    private LocalDateTime createdAt;
}
