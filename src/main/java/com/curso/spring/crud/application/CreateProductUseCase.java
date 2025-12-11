package com.curso.spring.crud.application;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.curso.spring.crud.domain.dto.requests.CreateProductRequest;
import com.curso.spring.crud.domain.dto.responses.CreateProductResponse;
import com.curso.spring.crud.domain.model.Product;
import com.curso.spring.crud.domain.services.ProductService;

@Component
public class CreateProductUseCase implements UseCaseWithRequest<CreateProductRequest, CreateProductResponse>{

    @Autowired
    private ProductService productService;

    @Override
    public CreateProductResponse with(CreateProductRequest request) {
        Optional<Product> newProduct = productService.save(new Product(
            request.getName(), request.getDescription(), request.getPrice()
        ));

        return newProduct.isEmpty()
            ? new CreateProductResponse(null)
            : new CreateProductResponse(newProduct.get().getId());
    }
    
}
