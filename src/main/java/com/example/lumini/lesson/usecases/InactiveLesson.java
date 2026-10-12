package com.example.lumini.lesson.usecases;

import com.example.lumini.lesson.domains.Lesson;
import com.example.lumini.lesson.domains.enums.LessonStatus;
import com.example.lumini.lesson.gateways.LessonGateway;
import com.example.lumini.lesson.usecases.exceptions.LessonNotFoundException;
import com.example.lumini.shared.domain.enums.OutboxEvent;
import com.example.lumini.shared.services.OutboxService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class InactiveLesson {

    private final LessonGateway lessonGateway;
    private final OutboxService outboxService;

    @Transactional
    public void execute(final Long id) {
        log.info("Inactive lesson with id=[{}]", id);

        final Lesson lesson = lessonGateway.findByIdAndStatus(id, LessonStatus.ACTIVE)
                .orElseThrow(() -> new LessonNotFoundException(id));

        lesson.markAsInactive();
        lessonGateway.save(lesson);

        outboxService.save(lesson, OutboxEvent.LESSON_INACTIVATED);
    }
}
