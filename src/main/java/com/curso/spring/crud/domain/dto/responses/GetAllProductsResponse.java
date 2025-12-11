package com.curso.spring.crud.domain.dto.responses;

import java.util.List;

import com.curso.spring.crud.domain.model.Product;

public class GetAllProductsResponse {
    private final List<Product> productList;

    public GetAllProductsResponse(List<Product> productList) {
        this.productList = productList;
    }

    public List<Product> getProductList() {
        return productList;
    }
}
