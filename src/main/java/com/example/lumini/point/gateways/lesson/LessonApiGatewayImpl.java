package com.example.lumini.point.gateways.lesson;

import com.example.lumini.point.clients.LessonClient;
import com.example.lumini.point.clients.dtos.GetLessonByIdResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class LessonApiGatewayImpl implements LessonApiGateway {

    private final LessonClient lessonClient;

    @Override
    @Cacheable("lesson-api")
    public Optional<GetLessonByIdResponse> getById(final Long lessonId) {
        try {
            return Optional.of(lessonClient.getById(lessonId));
        } catch (final Exception ex) {
            return Optional.empty();
        }
    }
}
