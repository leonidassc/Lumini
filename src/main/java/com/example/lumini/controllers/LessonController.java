package com.example.lumini.controllers;

import com.example.lumini.controllers.dto.LessonResponse;
import com.example.lumini.domain.Lesson;
import com.example.lumini.usecases.GetAllUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController //comportamento na classe ou no metodo
//controller comunica direto com o front
//rest padrao de comunicação entre aplicações, seja entre o back x back, back x front
@RequestMapping("/api/v1/lessons")
@RequiredArgsConstructor
public class LessonController {

    private final GetAllUseCase getAllUseCase;


    @GetMapping
    public ResponseEntity<List<LessonResponse>> getAll() {
        final List<Lesson> lesson = getAllUseCase.execute();

        return ResponseEntity.ok().body(lesson.stream().map(LessonResponse::fromDomain).toList());
    }
}

