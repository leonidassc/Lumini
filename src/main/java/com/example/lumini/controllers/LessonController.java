package com.example.lumini.controllers;

import com.example.lumini.controllers.dto.CreateLessonRequest;
import com.example.lumini.controllers.dto.LessonResponse;
import com.example.lumini.domain.Lesson;
import com.example.lumini.usecases.CreateUseCase;
import com.example.lumini.usecases.GetAllUseCase;
import com.example.lumini.usecases.GetById;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //comportamento na classe ou no método
//controller comunica direto com o front
//rest padrao de comunicação entre aplicações, seja entre o back x back, back x front
@RequestMapping("/api/v1/lessons")
@RequiredArgsConstructor
public class LessonController {

    private final GetAllUseCase getAllUseCase;
    private final CreateUseCase createUseCase;
    private final GetById getById;

    @GetMapping
    public ResponseEntity<List<LessonResponse>> getAll() {
        final List<Lesson> lesson = getAllUseCase.execute();

        return ResponseEntity.ok().body(lesson.stream().map(LessonResponse::fromDomain).toList());
    }

    @PostMapping
    public ResponseEntity<LessonResponse> create(final @RequestBody CreateLessonRequest createLessonRequest) {
        final Lesson lessonToCreate = new Lesson(null, createLessonRequest.getDescription());
        final Lesson lesson = createUseCase.execute(lessonToCreate);
        return ResponseEntity.status(HttpStatus.CREATED).body(LessonResponse.fromDomain(lesson));
    }

    @GetMapping("/{id}")
    public ResponseEntity<LessonResponse> getById(final @PathVariable("id") Long id){
        final Lesson lesson = getById.execute(id);
        final LessonResponse lessonResponse = LessonResponse.fromDomain(lesson);
        return ResponseEntity.ok().body(lessonResponse);
    }
}

