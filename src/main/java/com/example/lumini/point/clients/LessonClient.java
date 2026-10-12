package com.example.lumini.point.clients;

import com.example.lumini.point.clients.dtos.GetLessonByIdResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "lesson", url = "http://localhost:8080/api/v1/lesson")
public interface LessonClient {

    @GetMapping("/{id}")
    GetLessonByIdResponse getById(final @PathVariable("id") Long lessonId);
}
