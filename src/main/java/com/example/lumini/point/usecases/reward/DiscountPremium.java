package com.example.lumini.point.usecases.reward;

import com.example.lumini.point.gateways.point.PointGateway;
import com.example.lumini.point.usecases.exceptions.PointNotFoundException;
import com.example.lumini.point.domains.Reward;
import com.example.lumini.point.domains.enums.RewardType;
import com.example.lumini.point.gateways.reward.RewardGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DiscountPremium {

    private static final Integer LEVEL_ONE_TOTAL_POINT = 10;

    private final PointGateway pointGateway;
    private final RewardGateway rewardGateway;

    @Transactional
    public void execute(final Long userId) {
        final Optional<Reward> rewardFound =
                rewardGateway.findByUserIdAndType(userId, RewardType.DISCOUNT_PREMIUM);

        if (rewardFound.isPresent()) {
            return;
        }

        final var point = pointGateway.findByUserId(userId)
                .orElseThrow(() -> new PointNotFoundException(userId));

        final Reward reward = Reward.builder()
                .userId(userId)
                .build();

        if (!hasEarnedPremiumDiscount(point.getTotal())) {
            return;
        }

        reward.earnPremiumDiscount();
        rewardGateway.save(reward);
    }

    public Boolean hasEarnedPremiumDiscount(final Integer totalPoint) {
        return LEVEL_ONE_TOTAL_POINT.equals(totalPoint);
    }
}
