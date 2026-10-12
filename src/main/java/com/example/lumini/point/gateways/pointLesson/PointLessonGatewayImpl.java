package com.example.lumini.point.gateways.pointLesson;

import com.example.lumini.point.domains.PointLesson;
import com.example.lumini.point.domains.enums.PointLessonStatus;
import com.example.lumini.point.entities.PointLessonEntity;
import com.example.lumini.point.repositories.PointLessonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PointLessonGatewayImpl implements PointLessonGateway {

    private final PointLessonRepository pointLessonRepository;

    @Override
    public PointLesson save(final PointLesson pointLesson) {
        return pointLessonRepository
                .save(PointLessonEntity.fromDomain(pointLesson))
                .toDomain();
    }

    @Override
    public Optional<PointLesson> findByIdAndStatus(final Long id, final PointLessonStatus status) {
        return pointLessonRepository.findByIdAndStatus(id, status.name())
                .map(PointLessonEntity::toDomain);
    }
}
