package com.example.lumini.lesson.usecases;

import com.example.lumini.lesson.domains.Lesson;
import com.example.lumini.lesson.gateways.LessonGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FindById {

    private final LessonGateway lessonGateway;

    public Optional<Lesson> execute(final Long id) {
        return lessonGateway.findById(id);
    }
}
