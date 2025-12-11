package com.curso.spring.crud.application;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.curso.spring.crud.domain.dto.responses.GetAllProductsResponse;
import com.curso.spring.crud.domain.services.ProductService;

@Component
public class GetAllProductsUseCase implements UseCase<GetAllProductsResponse> {
    @Autowired
    private ProductService productService;

    @Override
    public GetAllProductsResponse with() {
        return new GetAllProductsResponse(productService.findAll());
    }

}
