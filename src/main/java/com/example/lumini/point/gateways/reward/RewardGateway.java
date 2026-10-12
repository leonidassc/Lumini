package com.example.lumini.point.gateways.reward;

import com.example.lumini.point.domains.Reward;
import com.example.lumini.point.domains.enums.RewardType;

import java.util.Optional;

public interface RewardGateway {
    Reward save(Reward reward);
    Optional<Reward> findByUserIdAndType(Long userid, RewardType type);
}
