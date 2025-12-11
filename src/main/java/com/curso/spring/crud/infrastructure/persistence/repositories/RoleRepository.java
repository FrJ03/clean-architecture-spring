package com.curso.spring.crud.infrastructure.persistence.repositories;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.curso.spring.crud.infrastructure.persistence.entities.RoleEntity;

public interface RoleRepository extends CrudRepository<RoleEntity, Long> {
    Optional<RoleEntity> findByName(String name);
}
