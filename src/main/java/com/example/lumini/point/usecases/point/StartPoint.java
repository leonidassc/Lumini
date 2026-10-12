package com.example.lumini.point.usecases.point;

import com.example.lumini.point.domains.Point;
import com.example.lumini.point.gateways.point.PointGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class StartPoint {

    private final PointGateway pointGateway;

    @Transactional
    public Point execute(final Point point) {
        point.start();
        return pointGateway.save(point);
    }
}
