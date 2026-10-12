package com.example.lumini.point.usecases.pointLesson;

import com.example.lumini.point.domains.Point;
import com.example.lumini.point.domains.PointLesson;
import com.example.lumini.point.gateways.lesson.LessonApiGateway;
import com.example.lumini.point.gateways.pointLesson.PointLessonGateway;
import com.example.lumini.point.gateways.user.UserApiGateway;
import com.example.lumini.point.usecases.exceptions.LessonNotFoundException;
import com.example.lumini.point.usecases.exceptions.UserNotFoundException;
import com.example.lumini.point.usecases.point.StartPoint;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class StartPointLesson {

    private final StartPoint startPoint;
    private final UserApiGateway userApiGateway;
    private final LessonApiGateway lessonApiGateway;
    private final PointLessonGateway pointLessonGateway;

    @Transactional
    public PointLesson execute(final PointLesson pointLesson) {
        final var user = userApiGateway.getById(pointLesson.getUserId());

        if (user.isEmpty()) {
            throw new UserNotFoundException(pointLesson.getUserId());
        }

        final var lesson = lessonApiGateway.getById(pointLesson.getLessonId());

        if (lesson.isEmpty()) {
            throw new LessonNotFoundException(pointLesson.getId());
        }

        startPoint.execute(Point.builder()
                .userId(pointLesson.getUserId())
                .build());

        pointLesson.markStarted();
        return pointLessonGateway.save(pointLesson);
    }
}
