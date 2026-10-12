package com.example.lumini.point.controllers.pointLesson;

import com.example.lumini.point.controllers.pointLesson.dtos.CompletePointLessonResponse;
import com.example.lumini.point.controllers.pointLesson.dtos.StartPointLessonRequest;
import com.example.lumini.point.controllers.pointLesson.dtos.StartPointLessonResponse;
import com.example.lumini.point.domains.PointLesson;
import com.example.lumini.point.usecases.pointLesson.CompletePointLesson;
import com.example.lumini.point.usecases.pointLesson.StartPointLesson;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/point-lesson")
@RequiredArgsConstructor
public class PointLessonController {

    private final StartPointLesson startPointLesson;
    private final CompletePointLesson completePointLesson;

    @PostMapping
    public ResponseEntity<StartPointLessonResponse> start(final @RequestBody StartPointLessonRequest request) {
        final PointLesson pointLesson = startPointLesson.execute(request.toDomain());
        return ResponseEntity.status(HttpStatus.CREATED).body(StartPointLessonResponse.fromDomain(pointLesson));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<CompletePointLessonResponse> complete(final @PathVariable("id") Long id) {
        final PointLesson pointLesson = completePointLesson.execute(id);
        return ResponseEntity.ok().body(CompletePointLessonResponse.fromDomain(pointLesson));
    }
}
