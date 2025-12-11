package com.curso.spring.crud.infrastructure.persistence.mappers;

public interface DataMapper<T, Q> {
    T toModel(Q entity);
    Q fromModel(T model);
}
