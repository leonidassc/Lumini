package com.example.lumini.user.gateways;

import com.example.lumini.user.domains.User;

import java.util.Optional;

public interface UserGateway {
    User save(User user);
    Optional<User> findById(Long id);
}
