package com.curso.spring.crud.infrastructure.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.curso.spring.crud.application.CreateUserUseCase;
import com.curso.spring.crud.domain.dto.requests.CreateUserRequest;
import com.curso.spring.crud.domain.dto.responses.CreateUserResponse;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private CreateUserUseCase createUserUseCase;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody CreateUserRequest request, BindingResult result) {
        if(result.hasFieldErrors()) {
            return ResponseEntity
                .badRequest()
                .body("Invalid request");
        }

        CreateUserResponse body = createUserUseCase.with(request);

        return body.getId() != null
            ? ResponseEntity
                .status(201)
                .body(body)
            : ResponseEntity
                .badRequest()
                .body("User could not be created");
    }
}
