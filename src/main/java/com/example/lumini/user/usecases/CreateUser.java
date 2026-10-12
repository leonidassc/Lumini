package com.example.lumini.user.usecases;

import com.example.lumini.user.domains.User;
import com.example.lumini.user.gateways.UserGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateUser {

    private final UserGateway userGateway;

    @Transactional
    public User execute(final User user) {
        return userGateway.save(user);
    }
}
