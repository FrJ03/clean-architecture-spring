package com.curso.spring.crud.application;

import org.springframework.stereotype.Component;

import com.curso.spring.crud.domain.dto.requests.DeleteProductRequest;
import com.curso.spring.crud.domain.dto.responses.DeleteProductResponse;
import com.curso.spring.crud.domain.model.Product;
import com.curso.spring.crud.domain.services.ProductService;

@Component
public class DeleteProductUseCase implements UseCaseWithRequest<DeleteProductRequest, DeleteProductResponse>{

    private ProductService productService;

    @Override
    public DeleteProductResponse with(DeleteProductRequest request) {
        return new DeleteProductResponse(
            productService.delete(new Product(request.getId()))
        );
    }
}
