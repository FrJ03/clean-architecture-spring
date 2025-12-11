package com.curso.spring.crud.infrastructure.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.curso.spring.crud.domain.model.Product;
import com.curso.spring.crud.domain.services.ProductService;
import com.curso.spring.crud.infrastructure.persistence.entities.ProductEntity;
import com.curso.spring.crud.infrastructure.persistence.mappers.ProductDataMapper;
import com.curso.spring.crud.infrastructure.persistence.repositories.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ProductDataMapper productDataMapper;

    @Transactional
    @Override
    public List<Product> findAll() {
        return ((List<ProductEntity>) productRepository.findAll())
            .stream()    
            .map(entity -> productDataMapper.toModel(entity))
            .toList();
    }

    @Transactional
    @Override
    public Optional<Product> findById(Long id) {
        Optional<ProductEntity> product = productRepository.findById(id);

        return product.isPresent()
            ? Optional.of(productDataMapper.toModel(product.get()))
            : Optional.empty();
    }

    @Transactional
    @Override
    public Optional<Product> save(Product product) {
        if(productRepository.findById(product.getId()).isEmpty()) {
            return Optional.of(productDataMapper.toModel(
                productRepository.save(
                    productDataMapper.fromModel(product))));
        } else return Optional.empty();
    }

    @Transactional
    @Override
    public boolean delete(Product product) {
        Optional<ProductEntity> entity = productRepository.findById(product.getId());

        if(entity.isPresent()) {
            productRepository.deleteById(product.getId());
            return false;
        } else return false;
    }
}
