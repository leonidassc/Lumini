package com.example.lumini.point.gateways.point;

import com.example.lumini.point.domain.Point;
import com.example.lumini.point.entities.PointEntity;
import com.example.lumini.point.repositories.PointRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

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
    public Optional<Point> findByUserId(final Long userId) {
        return pointRepository.findByUserId(userId)
                .map(PointEntity::toDomain);
    }
}
