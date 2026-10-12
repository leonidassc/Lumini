package com.example.lumini.reward.clients;

import com.example.lumini.reward.clients.dtos.GetPointByUserIdResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "pointClient", url = "http://localhost:8080/api/v1/point")
public interface PointClient {

    @GetMapping("/user/{userId}")
    GetPointByUserIdResponse getPointByUserId(final @PathVariable("userId") Long userId);
}
