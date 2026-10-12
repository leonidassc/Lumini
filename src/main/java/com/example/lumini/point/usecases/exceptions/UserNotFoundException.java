package com.example.lumini.point.usecases.exceptions;

public class UserNotFoundException extends RuntimeException {
    private static final String MSG = "User with id=%s not found";

    public UserNotFoundException(final Long id) {
        super(String.format(MSG, id));
    }
}
