package com.example.lumini.point.gateways.user;

import com.example.lumini.point.clients.UserClient;
import com.example.lumini.point.clients.dtos.GetUserByIdResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserApiGatewayImpl implements UserApiGateway {

    private final UserClient userClient;

    @Cacheable("user")
    public Optional<GetUserByIdResponse> getById(final Long id) {
        try {
            return Optional.of(userClient.getById(id));
        } catch (final Exception ex) {
            return Optional.empty();
        }
    }
}
