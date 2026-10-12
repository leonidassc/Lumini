package com.example.lumini.user.controllers;

import com.example.lumini.user.controllers.dtos.CreateUserRequest;
import com.example.lumini.user.controllers.dtos.CreateUserResponse;
import com.example.lumini.user.controllers.dtos.GetUserResponse;
import com.example.lumini.user.domains.User;
import com.example.lumini.user.usecases.CreateUser;
import com.example.lumini.user.usecases.FindUserById;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final CreateUser createUser;
    private final FindUserById findUserById;

    @PostMapping
    public ResponseEntity<CreateUserResponse> create(final @RequestBody CreateUserRequest request) {
        final User user = createUser.execute(request.toDomain());
        return ResponseEntity.status(HttpStatus.CREATED).body(CreateUserResponse.fromDomain(user));
    }

    @GetMapping("/{id}")
    public ResponseEntity<GetUserResponse> getById(final @PathVariable("id") Long id) {
        final User user = findUserById.execute(id);
        return ResponseEntity.ok().body(GetUserResponse.fromDomain(user));
    }
}
