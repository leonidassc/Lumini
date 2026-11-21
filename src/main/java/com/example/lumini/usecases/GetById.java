package com.example.lumini.usecases;

import com.example.lumini.controllers.LessonController;
import com.example.lumini.controllers.dto.LessonResponse;
import com.example.lumini.domain.Lesson;
import com.example.lumini.entities.LessonEntity;
import com.example.lumini.gateways.LessonGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
@RequiredArgsConstructor
public class GetById {

    public final LessonGateway lessonGateway;

    public Lesson execute(final Long id){
        return lessonGateway.findById(id);
    }
}
