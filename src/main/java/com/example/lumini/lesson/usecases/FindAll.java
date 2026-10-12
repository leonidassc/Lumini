package com.example.lumini.lesson.usecases;

import com.example.lumini.lesson.domains.Lesson;
import com.example.lumini.lesson.gateways.LessonGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FindAll {

    private final LessonGateway lessonGateway;

    public List<Lesson> execute() {
        return lessonGateway.findAll();
    }
}
