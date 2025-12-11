package com.curso.spring.crud.domain.dto.requests;

public class GetProductRequest {
    private final Long id;

    public GetProductRequest(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}
