package com.example.lumini.point.usecases.point;

import com.example.lumini.point.domains.Point;
import com.example.lumini.point.gateways.point.PointGateway;
import com.example.lumini.point.usecases.exceptions.PointNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EarnPoint {

    private final PointGateway pointGateway;

    @Transactional
    public Point execute(final Long userId) {
        final Point point = pointGateway.findByUserId(userId)
                        .orElseThrow(() -> new PointNotFoundException(userId));

        point.earn();
        return pointGateway.save(point);
    }
}
