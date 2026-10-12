package com.example.lumini.reward.usecases;

import com.example.lumini.reward.domains.Reward;
import com.example.lumini.reward.domains.enums.RewardType;
import com.example.lumini.reward.gateways.point.PointApiGateway;
import com.example.lumini.reward.gateways.reward.RewardGateway;
import com.example.lumini.reward.usecases.execeptions.PointNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DiscountPremium {

    private static final Integer LEVEL_ONE_TOTAL_POINT = 10;

    private final RewardGateway rewardGateway;
    private final PointApiGateway pointApiGateway;

    @Transactional
    public void execute(final Long userId) {
        final Optional<Reward> rewardFound =
                rewardGateway.findByUserIdAndType(userId, RewardType.DISCOUNT_PREMIUM);

        if (rewardFound.isPresent()) {
            return;
        }

        final var point = pointApiGateway.getPointByUserId(userId)
                .orElseThrow(() -> new PointNotFoundException(userId));

        final Reward reward = Reward.builder()
                .userId(userId)
                .build();

        if (!hasEarnedPremiumDiscount(point.total())) {
            return;
        }

        reward.earnPremiumDiscount();
        rewardGateway.save(reward);
    }

    public Boolean hasEarnedPremiumDiscount(final Integer totalPoint) {
        return LEVEL_ONE_TOTAL_POINT.equals(totalPoint);
    }
}
