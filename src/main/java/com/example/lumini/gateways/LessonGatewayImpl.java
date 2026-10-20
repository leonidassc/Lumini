package com.example.lumini.gateways;

import com.example.lumini.domain.Lesson;
import com.example.lumini.entities.LessonEntity;
import com.example.lumini.repositories.LessonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@RequiredArgsConstructor
@Component
public class LessonGatewayImpl implements LessonGateway {
    private final LessonRepository lessonRepository;

     @Override
     public List<Lesson> getAll(){
         return lessonRepository.findAll().stream().map(LessonEntity::toDomain).toList();

     }

}
