package com.example.lumini.controllers.dto;

import lombok.Getter;

@Getter
public class LessonResponse {
    private Long id;
    private String description;

    public LessonResponse(final Long id, final String description) {
        this.id = id;
        this.description = description;

    }

}
