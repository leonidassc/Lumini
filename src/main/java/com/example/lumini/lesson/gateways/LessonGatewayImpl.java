package com.example.lumini.lesson.gateways;

import com.example.lumini.lesson.domains.Lesson;
import com.example.lumini.lesson.domains.enums.LessonStatus;
import com.example.lumini.lesson.entities.LessonEntity;
import com.example.lumini.lesson.repositories.LessonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class LessonGatewayImpl implements LessonGateway {

    private final LessonRepository lessonRepository;

    @Override
    public Lesson save(final Lesson lesson) {
        return lessonRepository
                .save(LessonEntity.fromDomain(lesson))
                .toDomain();
    }

    @Override
    public Optional<Lesson> findById(final Long id) {
        return lessonRepository.findById(id)
                .map(LessonEntity::toDomain);
    }

    @Override
    public List<Lesson> findAll() {
        return lessonRepository.findAll()
                .stream()
                .map(LessonEntity::toDomain)
                .toList();
    }

    @Override
    public Optional<Lesson> findByIdAndStatus(final Long id, final LessonStatus lessonStatus) {
        return lessonRepository.findByIdAndStatus(id, lessonStatus.name())
                .map(LessonEntity::toDomain);
    }
}
