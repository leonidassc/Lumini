package com.example.lumini.reward.gateways.reward;

import com.example.lumini.reward.domains.Reward;
import com.example.lumini.reward.domains.enums.RewardType;

import java.util.Optional;

public interface RewardGateway {
    Reward save(Reward reward);
    Optional<Reward> findByUserIdAndType(Long userid, RewardType type);
}
