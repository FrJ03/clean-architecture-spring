package com.curso.spring.crud.domain.dto.responses;

import com.curso.spring.crud.domain.model.Product;

public class GetProductResponse {
    private final Product product;

    public GetProductResponse(Product product) {
        this.product = product;
    }

    public Product getProduct() {
        return product;
    }
}
