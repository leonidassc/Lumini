package com.example.lumini.reward.gateways.reward;

import com.example.lumini.reward.domains.Reward;
import com.example.lumini.reward.domains.enums.RewardType;
import com.example.lumini.reward.entities.RewardEntity;
import com.example.lumini.reward.repositories.RewardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class RewardGatewayImpl implements RewardGateway {

    private final RewardRepository rewardRepository;

    @Override
    public Reward save(final Reward reward) {
        return rewardRepository.save(RewardEntity.fromDomain(reward))
                .toDomain();
    }

    @Override
    public Optional<Reward> findByUserIdAndType(final Long userId, final RewardType rewardType) {
        return rewardRepository.findByUserIdAndType(userId, rewardType.name())
                .map(RewardEntity::toDomain);
    }
}
