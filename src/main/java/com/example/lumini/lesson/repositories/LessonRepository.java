package com.example.lumini.lesson.repositories;

import com.example.lumini.lesson.entities.LessonEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LessonRepository extends JpaRepository<LessonEntity, Long> {

    public Optional<LessonEntity> findByIdAndStatus(final Long id, final String status);
}
