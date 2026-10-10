package com.example.lumini.gateways;

import com.example.lumini.domain.Lesson;
import com.example.lumini.repositories.LessonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class LessonGatewayImpl implements LessonGateway {
    private final LessonRepository lessonRepository;

     @Override
     public Lesson getAll(){
         return lessonRepository.findAll();
     }

}
