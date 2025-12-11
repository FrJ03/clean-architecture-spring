package com.curso.spring.crud.infrastructure.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.curso.spring.crud.application.GetAllProductsUseCase;
import com.curso.spring.crud.domain.dto.responses.GetAllProductsResponse;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private GetAllProductsUseCase getAllProducts;

    @GetMapping
    public ResponseEntity<GetAllProductsResponse> getProducts() {
        return ResponseEntity
            .status(HttpStatus.OK)
            .body(getAllProducts.with());
    }
}
