package com.example.lumini.controllers.dto;

import com.example.lumini.domain.Lesson;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@AllArgsConstructor
@Setter
public class LessonResponse {
    private Long id;
    private String description;

    public static LessonResponse fromDomain(final Lesson lesson){
        return new LessonResponse(lesson.getId(), lesson.getDescription());

    }


}

