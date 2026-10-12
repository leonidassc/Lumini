package com.example.lumini.reward.gateways;

import com.example.lumini.reward.domains.Reward;
import com.example.lumini.reward.entities.RewardEntity;
import com.example.lumini.reward.repositories.RewardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RewardGatewayImpl implements RewardGateway {

    private final RewardRepository rewardRepository;

    @Override
    public Reward save(final Reward reward) {
        return rewardRepository.save(RewardEntity.fromDomain(reward))
                .toDomain();
    }

}
