package com.example.lumini.lesson.controllers;

import com.example.lumini.lesson.controllers.dtos.*;
import com.example.lumini.lesson.domains.Lesson;
import com.example.lumini.lesson.usecases.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/lesson")
@RequiredArgsConstructor
public class LessonController {

    private final Create create;
    private final FindAll findAll;
    private final FindById findById;
    private final DoneLesson doneLesson;
    private final InactiveLesson inactiveLesson;

    @GetMapping
    public ResponseEntity<List<LessonFindResponse>> findAll() {
        final List<Lesson> lessons = findAll.execute();
        return ResponseEntity.ok().body(lessons.stream().map(LessonFindResponse::fromDomain).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LessonFindResponse> findLesson(final @PathVariable Long id) {
        final Optional<Lesson> lesson = findById.execute(id);
        return lesson.map(value -> ResponseEntity.ok().body(LessonFindResponse.fromDomain(value)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<LessonResponse> create(final @RequestBody LessonRequest lessonRequest) {
        final Lesson lesson = create.execute(lessonRequest.toDomain());
        return ResponseEntity.status(HttpStatus.CREATED).body(LessonResponse.fromDomain(lesson));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> inactiveLesson(final @PathVariable Long id) {
        inactiveLesson.execute(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/done")
    public ResponseEntity<Void> doneLesson(final @PathVariable Long id) {
        doneLesson.execute(id);
        return ResponseEntity.ok().build();
    }
}
