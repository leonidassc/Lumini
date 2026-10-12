package com.example.lumini.reward.entities;

import com.example.lumini.reward.domains.Reward;
import com.example.lumini.reward.domains.enums.RewardType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Builder
@Entity
@Table(name = "reward")
@NoArgsConstructor
@AllArgsConstructor
public class RewardEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type;

    private Long userId;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public static RewardEntity fromDomain(final Reward reward) {
        return RewardEntity.builder()
                .id(reward.getId())
                .type(reward.getType().name())
                .userId(reward.getUserId())
                .createdAt(reward.getCreatedAt())
                .updatedAt(reward.getUpdatedAt())
                .build();
    }

    public Reward toDomain() {
        return Reward.builder()
                .id(id)
                .type(RewardType.valueOf(type))
                .userId(userId)
                .createdAt(createdAt)
                .updatedAt(updatedAt)
                .build();
    }
}
