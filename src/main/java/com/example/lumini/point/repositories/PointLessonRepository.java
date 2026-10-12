package com.example.lumini.point.repositories;

import com.example.lumini.point.entities.PointLessonEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PointLessonRepository extends JpaRepository<PointLessonEntity, Long> {

    Optional<PointLessonEntity> findByIdAndStatus(final Long id, final String status);
}
