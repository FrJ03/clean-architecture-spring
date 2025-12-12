package com.curso.spring.crud.infrastructure.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.curso.spring.crud.domain.model.User;
import com.curso.spring.crud.domain.services.UserService;
import com.curso.spring.crud.infrastructure.persistence.entities.RoleEntity;
import com.curso.spring.crud.infrastructure.persistence.entities.UserEntity;
import com.curso.spring.crud.infrastructure.persistence.mappers.UserDataMapper;
import com.curso.spring.crud.infrastructure.persistence.repositories.RoleRepository;
import com.curso.spring.crud.infrastructure.persistence.repositories.UserRepository;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private UserDataMapper userDataMapper;

    @Transactional(readOnly = true)
    @Override
    public List<User> findAll() {
        return ((List<UserEntity>) userRepository.findAll()).stream()
            .map(userDataMapper::toModel)
            .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<User> findById(Long id) {
        return userRepository.findById(id)
            .map(userDataMapper::toModel);
    }

    @Transactional
    @Override
    public Optional<User> save(User user) {
        UserEntity userEntity = userDataMapper.fromModel(user);
        List<RoleEntity> roles = userEntity.getRoles().stream()
            .map(role -> roleRepository.findByName(role.getName()))
            .filter(Optional::isPresent)
            .map(Optional::get)
            .toList();

        userEntity.setRoles(roles);

        if(userRepository.findByUsername(userEntity.getUsername()).isPresent()) {
            return Optional.empty();
        }

        UserEntity savedUserEntity = userRepository.save(userEntity);
        return Optional.ofNullable(userDataMapper.toModel(savedUserEntity));
    }
}
