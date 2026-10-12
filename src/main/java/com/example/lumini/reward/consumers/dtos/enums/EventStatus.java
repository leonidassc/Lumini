package com.example.lumini.reward.consumers.dtos.enums;

public enum EventStatus {
    DONE;

    public static Boolean isDone(final String status) {
        return DONE.name().equalsIgnoreCase(status);
    }
}
