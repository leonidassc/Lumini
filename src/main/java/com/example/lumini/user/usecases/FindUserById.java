package com.example.lumini.user.usecases;

import com.example.lumini.user.domains.User;
import com.example.lumini.user.gateways.UserGateway;
import com.example.lumini.user.usecases.exceptions.UserNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindUserById {

    private final UserGateway userGateway;

    public User execute(final Long id) {
        return userGateway.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }
}
