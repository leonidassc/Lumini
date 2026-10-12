package com.example.lumini.reward.gateways;

import com.example.lumini.reward.domains.Reward;

public interface RewardGateway {
    Reward save(Reward reward);
}
