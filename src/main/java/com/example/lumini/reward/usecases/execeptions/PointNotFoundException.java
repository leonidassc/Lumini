package com.example.lumini.reward.usecases.execeptions;

public class PointNotFoundException extends RuntimeException {
    private static final String MSG = "Point with userId=%s not found";

    public PointNotFoundException(final Long userId) {
        super(String.format(MSG, userId));
    }
}
