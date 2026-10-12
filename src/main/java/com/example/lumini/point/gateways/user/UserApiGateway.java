package com.example.lumini.point.gateways.user;

import com.example.lumini.point.clients.dtos.GetUserByIdResponse;

import java.util.Optional;

public interface UserApiGateway {
    Optional<GetUserByIdResponse> getById(Long id);
}
