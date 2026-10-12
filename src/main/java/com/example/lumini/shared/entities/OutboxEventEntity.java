package com.example.lumini.shared.entities;

import com.example.lumini.shared.domain.Outbox;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Builder
@Table(name = "outbox")
@AllArgsConstructor
@NoArgsConstructor
public class OutboxEventEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String payload;
    private String event;
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public static OutboxEventEntity fromDomain(final Outbox outbox) {
        return OutboxEventEntity.builder()
                .payload(outbox.getPayload())
                .event(outbox.getEvent().name())
                .build();
    }
}
