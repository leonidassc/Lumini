package com.example.lumini.point.usecases.point;

import com.example.lumini.point.domains.Point;
import com.example.lumini.point.gateways.point.PointGateway;
import com.example.lumini.point.usecases.exceptions.PointNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindByUserId {

    private final PointGateway pointGateway;

    public Point execute(final Long userId) {
        return pointGateway.findByUserId(userId)
                .orElseThrow(() -> new PointNotFoundException(userId));
    }
}
