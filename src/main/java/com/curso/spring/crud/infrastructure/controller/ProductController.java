package com.curso.spring.crud.infrastructure.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.curso.spring.crud.application.GetAllProductsUseCase;
import com.curso.spring.crud.application.GetProductUseCase;
import com.curso.spring.crud.domain.dto.requests.GetProductRequest;
import com.curso.spring.crud.domain.dto.responses.GetAllProductsResponse;
import com.curso.spring.crud.domain.dto.responses.GetProductResponse;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private GetAllProductsUseCase getAllProducts;

    @Autowired
    private GetProductUseCase getProduct;

    @GetMapping
    public ResponseEntity<GetAllProductsResponse> getProducts() {
        return ResponseEntity
            .status(HttpStatus.OK)
            .body(getAllProducts.with());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProduct(@PathVariable Long id) {
        GetProductResponse body = getProduct.with(new GetProductRequest(id));

        return body.getProduct() == null
            ? ResponseEntity.notFound().build()
            : ResponseEntity
                .status(HttpStatus.OK)
                .body(body);
    }
}
