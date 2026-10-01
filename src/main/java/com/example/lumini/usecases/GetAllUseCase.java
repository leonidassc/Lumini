package com.example.lumini.usecases;

import com.example.lumini.controllers.dto.LessonResponse;
import com.example.lumini.domain.Lesson;
import org.springframework.stereotype.Service;

@Service
public class GetAllUseCase {
    public Lesson execute(){
        final Lesson lesson = new Lesson(1l,"Lição soma");
        return lesson;
    }

}
