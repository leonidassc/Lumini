package com.example.lumini.point.gateways.point;

import com.example.lumini.point.domains.Point;
import com.example.lumini.point.entities.PointEntity;
import com.example.lumini.point.repositories.PointRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PointGatewayImpl implements PointGateway {

    private final PointRepository pointRepository;

    @Override
    public Point save(final Point point) {
        return pointRepository.save(PointEntity.fromDomain(point))
                .toDomain();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Point> findByUserId(final Long userId) {
        return pointRepository.findByUserId(userId)
                .map(PointEntity::toDomain);
    }
}
