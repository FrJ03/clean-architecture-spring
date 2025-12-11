package com.curso.spring.crud.domain.dto.responses;

public class CreateUserResponse {
    private final Long id;

    public CreateUserResponse(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}
