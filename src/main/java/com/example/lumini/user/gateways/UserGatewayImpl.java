package com.example.lumini.user.gateways;

import com.example.lumini.user.domains.User;
import com.example.lumini.user.entities.UserEntity;
import com.example.lumini.user.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserGatewayImpl implements UserGateway {

    private final UserRepository userRepository;

    @Override
    public User save(final User user) {
        return userRepository.save(UserEntity.fromDomain(user))
                .toDomain();
    }

    @Override
    public Optional<User> findById(final Long id) {
        return userRepository.findById(id)
                .map(UserEntity::toDomain);
    }
}
