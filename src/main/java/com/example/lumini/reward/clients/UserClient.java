package com.example.lumini.reward.clients;

import com.example.lumini.reward.clients.dtos.GetUserByIdResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "userClient", url = "http://localhost:8080/api/v1/user")
public interface UserClient {

    @GetMapping("/{id}")
    GetUserByIdResponse getById(final @PathVariable("id") Long id);
}
