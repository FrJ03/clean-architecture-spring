package com.curso.spring.crud.domain.services;

import java.util.List;
import java.util.Optional;

import com.curso.spring.crud.domain.model.Product;

public interface ProductService {
    List<Product> findAll();
    Optional<Product> findById(Long id);
    Optional<Product> save(Product product);
    boolean delete(Product product);
}
