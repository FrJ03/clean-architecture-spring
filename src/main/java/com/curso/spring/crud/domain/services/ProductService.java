package com.curso.spring.crud.domain.services;

import java.util.Optional;

import com.curso.spring.crud.domain.model.Product;

public interface ProductService {
    Optional<Product> save(Product product);
}
