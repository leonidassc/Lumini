package com.example.lumini.controllers;

import com.example.lumini.controllers.dto.LessonResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController //comportamento na classe ou no metodo
//controller comunica direto com o front
//rest padrao de comunicação entre aplicações, seja entre o back x back, back x front
@RequestMapping("/api/v1/lessons")
public class LessonController {

    @GetMapping
    public ResponseEntity<LessonResponse> getAll() {
        final LessonResponse lessonResponse = new LessonResponse(1l, "Lição de soma");






        return ResponseEntity.ok().body(lessonResponse);
    }




}

