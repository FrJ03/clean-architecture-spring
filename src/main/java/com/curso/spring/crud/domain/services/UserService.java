package com.curso.spring.crud.domain.services;

import java.util.List;
import java.util.Optional;

import com.curso.spring.crud.domain.model.User;

public interface UserService {
    List<User> findAll();

    Optional<User> findById(Long id);

    Optional<User> save(User user);
}
