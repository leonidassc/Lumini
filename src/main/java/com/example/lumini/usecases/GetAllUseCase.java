package com.example.lumini.usecases;

import com.example.lumini.controllers.dto.LessonResponse;
import org.springframework.stereotype.Service;

@Service
public class GetAllUseCase {
    public LessonResponse execute(){
        final LessonResponse lessonResponse = new LessonResponse(1l,"Lição soma");
        return lessonResponse;
    }

}
