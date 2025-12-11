package com.curso.spring.crud.domain.dto.responses;

public class DeleteProductResponse {
    private final Boolean deleted;

    public DeleteProductResponse(Boolean deleted) {
        this.deleted = deleted;
    }

    public Boolean getDeleted() {
        return deleted;
    }
}
