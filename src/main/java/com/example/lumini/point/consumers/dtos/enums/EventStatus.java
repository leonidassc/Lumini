package com.example.lumini.point.consumers.dtos.enums;

public enum EventStatus {
    DONE;

    public static Boolean isDone(final String status) {
        return DONE.name().equalsIgnoreCase(status);
    }
}
