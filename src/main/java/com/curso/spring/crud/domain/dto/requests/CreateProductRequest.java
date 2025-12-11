package com.curso.spring.crud.domain.dto.requests;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class CreateProductRequest {
    @NotEmpty
    private String name;
    
    @NotEmpty
    private String description;
    
    @NotEmpty
    @NotNull
    private Long price;
    
    public CreateProductRequest() {
    }

    public CreateProductRequest(String name, String description, Long price) {
        this.name = name;
        this.description = description;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    
}
