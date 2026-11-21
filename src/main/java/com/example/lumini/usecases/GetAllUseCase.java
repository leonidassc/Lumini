package com.example.lumini.usecases;

import com.example.lumini.domain.Lesson;
import com.example.lumini.gateways.LessonGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetAllUseCase {
    private final LessonGateway lessonGateway;

    public List<Lesson> execute(){
        final List<Lesson> lesson = lessonGateway.getAll();

        return lesson;
    }


}
