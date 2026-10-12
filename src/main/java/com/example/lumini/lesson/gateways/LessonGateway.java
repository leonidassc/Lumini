package com.example.lumini.lesson.gateways;

import com.example.lumini.lesson.domains.Lesson;
import com.example.lumini.lesson.domains.enums.LessonStatus;

import java.util.List;
import java.util.Optional;

public interface LessonGateway {

   Lesson save(Lesson lesson);

   Optional<Lesson> findById(Long id);

   List<Lesson> findAll();

   Optional<Lesson> findByIdAndStatus(Long id, LessonStatus lessonStatus);
}
