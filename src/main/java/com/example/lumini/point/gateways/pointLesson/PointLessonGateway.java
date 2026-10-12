package com.example.lumini.point.gateways.pointLesson;

import com.example.lumini.point.domains.PointLesson;
import com.example.lumini.point.domains.enums.PointLessonStatus;

import java.util.Optional;

public interface PointLessonGateway {
    PointLesson save(PointLesson pointLesson);
    Optional<PointLesson> findByIdAndStatus(Long id, PointLessonStatus status);
}
