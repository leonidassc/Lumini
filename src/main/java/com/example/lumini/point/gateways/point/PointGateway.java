package com.example.lumini.point.gateways.point;

import com.example.lumini.point.domains.Point;

import java.util.Optional;

public interface PointGateway {
    Point save(Point point);
    Optional<Point> findByUserId(Long userId);
}
