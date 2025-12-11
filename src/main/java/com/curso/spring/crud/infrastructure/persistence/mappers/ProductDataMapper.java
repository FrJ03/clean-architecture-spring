package com.curso.spring.crud.infrastructure.persistence.mappers;

import org.springframework.stereotype.Component;

import com.curso.spring.crud.domain.model.Product;
import com.curso.spring.crud.infrastructure.persistence.entities.ProductEntity;

@Component
public class ProductDataMapper implements DataMapper<Product, ProductEntity>{

    @Override
    public Product toModel(ProductEntity entity) {
        return new Product(
            entity.getId(),
            entity.getName(),
            entity.getDescription(),
            entity.getPrice()
        );
    }

    @Override
    public ProductEntity fromModel(Product model) {
        return new ProductEntity(
            model.getId(),
            model.getName(),
            model.getDescription(),
            model.getPrice()
        );
    }

}
