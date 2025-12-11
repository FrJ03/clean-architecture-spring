package com.curso.spring.crud.infrastructure.persistence.repositories;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.curso.spring.crud.infrastructure.persistence.entities.UserEntity;

public interface UserRepository extends CrudRepository<UserEntity, Long> {
    Optional<UserEntity> findByUsername(String username);
}
