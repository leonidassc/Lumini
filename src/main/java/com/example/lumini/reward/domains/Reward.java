package com.example.lumini.reward.domains;

import com.example.lumini.reward.domains.enums.RewardType;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Builder
@Getter
public class Reward {
    private final Long id;
    private final RewardType type;
    private final Long userId;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;
}
