package com.example.lumini.usecases;

import com.example.lumini.domain.Lesson;
import com.example.lumini.gateways.LessonGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateUseCase {
    private final LessonGateway lessonGateway;

    public Lesson execute(final Lesson lesson){
        return lessonGateway.save(lesson);
    }
}
