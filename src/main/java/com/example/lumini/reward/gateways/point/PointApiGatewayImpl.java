package com.example.lumini.reward.gateways.point;

import com.example.lumini.reward.clients.PointClient;
import com.example.lumini.reward.clients.dtos.GetPointByUserIdResponse;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PointApiGatewayImpl implements PointApiGateway {

    private final PointClient pointClient;

    @Override
    public Optional<GetPointByUserIdResponse> getPointByUserId(final Long userId) {
        try {
            return Optional.of(pointClient.getPointByUserId(userId));
        } catch (final FeignException.NotFound ex) {
            return Optional.empty();
        }
    }
}
