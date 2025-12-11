package com.curso.spring.crud.infrastructure.persistence.repositories;

import org.springframework.data.repository.CrudRepository;

import com.curso.spring.crud.infrastructure.persistence.entities.ProductEntity;

public interface ProductRepository extends  CrudRepository<ProductEntity, Long>{

}
