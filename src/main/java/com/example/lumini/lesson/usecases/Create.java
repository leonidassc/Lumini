package com.example.lumini.lesson.usecases;

import com.example.lumini.lesson.domains.Lesson;
import com.example.lumini.lesson.gateways.LessonGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class Create {

    private final LessonGateway lessonGateway;

    @Transactional
    public Lesson execute(final Lesson lesson) {
        return lessonGateway.save(lesson);
    }
}
