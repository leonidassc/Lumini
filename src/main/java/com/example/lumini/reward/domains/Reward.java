package com.example.lumini.reward.domains;

import com.example.lumini.reward.domains.enums.RewardType;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Builder
@Getter
public class Reward {
    private Long id;
    private RewardType type;
    private Long userId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public void earnPremiumDiscount() {
        this.type = RewardType.DISCOUNT_PREMIUM;
        this.updatedAt = LocalDateTime.now();
    }
}
