package com.example.lumini.gateways;

import com.example.lumini.domain.Lesson;
import com.example.lumini.entities.LessonEntity;
import com.example.lumini.repositories.LessonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@RequiredArgsConstructor
@Component
public class LessonGateway {
    private final LessonRepository lessonRepository;

     public List<Lesson> getAll(){
         return lessonRepository.findAll().stream().map(LessonEntity::toDomain).toList();

     }

     public Lesson save(final Lesson lesson){
         return lessonRepository.save(LessonEntity.fromDomain(lesson)).toDomain();
     }

     public Lesson findById(final Long id){
        return lessonRepository.findById(id).get().toDomain();
     }
}
