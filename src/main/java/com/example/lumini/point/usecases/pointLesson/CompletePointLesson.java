package com.example.lumini.point.usecases.pointLesson;

import com.example.lumini.point.domain.Point;
import com.example.lumini.point.domain.PointLesson;
import com.example.lumini.point.domain.enums.PointLessonStatus;
import com.example.lumini.point.gateways.pointLesson.PointLessonGateway;
import com.example.lumini.point.usecases.exceptions.PointLessonNotFoundException;
import com.example.lumini.point.usecases.point.EarnPoint;
import com.example.lumini.shared.domain.enums.OutboxEvent;
import com.example.lumini.shared.services.OutboxService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CompletePointLesson {

    private final EarnPoint earnPoint;
    private final OutboxService outboxService;
    private final PointLessonGateway pointLessonGateway;

    @Transactional
    public PointLesson execute(final Long id) {
        final PointLesson pointLesson = pointLessonGateway.findByIdAndStatus(id, PointLessonStatus.STARTED)
                        .orElseThrow(() -> new PointLessonNotFoundException(id));

        final Point point = earnPoint.execute(pointLesson.getUserId());

        final PointLesson pointLessonSaved = pointLessonGateway.save(pointLesson.markCompleted());

        if (point.hasReachingFirstLevel()) {
            outboxService.save(pointLessonSaved, OutboxEvent.LEVEL_ONE_REACHING);
        }

        return pointLessonSaved;
    }
}
