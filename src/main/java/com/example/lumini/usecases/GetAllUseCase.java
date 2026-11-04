package com.example.lumini.usecases;

import com.example.lumini.controllers.dto.LessonResponse;
import com.example.lumini.domain.Lesson;
import com.example.lumini.gateways.LessonGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class GetAllUseCase {
    private final LessonGateway lessonGateway;

    public List<Lesson> execute(){
        final List<Lesson> lesson = lessonGateway.getAll();

        return lesson;
    }


}
