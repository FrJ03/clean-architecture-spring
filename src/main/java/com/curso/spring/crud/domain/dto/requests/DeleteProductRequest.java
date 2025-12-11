package com.curso.spring.crud.domain.dto.requests;

public class DeleteProductRequest {
    private final Long id;

    public DeleteProductRequest(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}
