package com.example.lumini.lesson.usecases;

import com.example.lumini.lesson.domains.Lesson;
import com.example.lumini.lesson.gateways.LessonGateway;
import com.example.lumini.shared.domain.enums.OutboxEvent;
import com.example.lumini.shared.services.OutboxService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class Create {

    private final LessonGateway lessonGateway;
    private final OutboxService outboxService;

    @Transactional
    public Lesson execute(final Lesson lesson) {
        final Lesson lessonCreated = lessonGateway.save(lesson);

        outboxService.save(lesson, OutboxEvent.LESSON_CREATED);

        return lessonCreated;
    }
}
