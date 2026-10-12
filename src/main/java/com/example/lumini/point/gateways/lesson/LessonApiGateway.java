package com.example.lumini.point.gateways.lesson;

import com.example.lumini.point.clients.dtos.GetLessonByIdResponse;

import java.util.Optional;

public interface LessonApiGateway {
    Optional<GetLessonByIdResponse> getById(Long lessonId);
}
