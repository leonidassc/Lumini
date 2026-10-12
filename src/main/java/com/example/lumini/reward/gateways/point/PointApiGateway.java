package com.example.lumini.reward.gateways.point;

import com.example.lumini.reward.clients.dtos.GetPointByUserIdResponse;

import java.util.Optional;

public interface PointApiGateway {
    Optional<GetPointByUserIdResponse> getPointByUserId(Long userId);
}
