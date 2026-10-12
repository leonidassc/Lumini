package com.example.lumini.point.gateways.pointLesson;

import com.example.lumini.point.domain.PointLesson;
import com.example.lumini.point.domain.enums.PointLessonStatus;

import java.util.Optional;

public interface PointLessonGateway {
    PointLesson save(PointLesson pointLesson);
    Optional<PointLesson> findByIdAndStatus(Long id, PointLessonStatus status);
}
