package com.curso.spring.crud.application;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.curso.spring.crud.domain.dto.requests.GetProductRequest;
import com.curso.spring.crud.domain.dto.responses.GetProductResponse;
import com.curso.spring.crud.domain.services.ProductService;

@Component
public class GetProductUseCase implements UseCaseWithRequest<GetProductRequest, GetProductResponse> {
    @Autowired
    private ProductService productService;

    @Override
    public GetProductResponse with(GetProductRequest request) {
        return new GetProductResponse(productService.findById(request.getId()).orElse(null));
    }
}
