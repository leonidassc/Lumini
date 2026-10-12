package com.example.lumini.point.controllers.point;

import com.example.lumini.point.controllers.point.dtos.FindByUserIdResponse;
import com.example.lumini.point.domains.Point;
import com.example.lumini.point.usecases.point.FindByUserId;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/point")
@RequiredArgsConstructor
public class PointController {

    private final FindByUserId findByUserId;

    @GetMapping("/user/{id}")
    public ResponseEntity<FindByUserIdResponse> execute(final @PathVariable("id") Long id) {
        final Point point = findByUserId.execute(id);
        return ResponseEntity.ok().body(FindByUserIdResponse.fromDomain(point));
    }
}
