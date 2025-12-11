package com.curso.spring.crud.infrastructure.persistence.mappers;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.curso.spring.crud.domain.model.User;
import com.curso.spring.crud.infrastructure.persistence.entities.UserEntity;

@Component
public class UserDataMapper implements DataMapper<User, UserEntity>{
    @Autowired
    private RoleDataMapper roleDataMapper;

    @Override
    public User toModel(UserEntity entity) {
        User user = new User();
        user.setId(entity.getId());
        user.setUsername(entity.getUsername());
        user.setPassword(entity.getPassword());
        if(entity.getRoles() != null){
            user.setRoles(entity.getRoles().stream()
                .map(roleDataMapper::toModel)
                .toList());
        } else {
            user.setRoles(Arrays.asList());
        }

        return user;
    }

    @Override
    public UserEntity fromModel(User model) {
        UserEntity userEntity = new UserEntity();
        userEntity.setId(model.getId());
        userEntity.setUsername(model.getUsername());
        userEntity.setPassword(model.getPassword());
        if(model.getRoles() != null){
            userEntity.setRoles(model.getRoles().stream()
                .map(roleDataMapper::fromModel)
                .toList());
        } else {
            userEntity.setRoles(Arrays.asList());
        }

        return userEntity;
    }
}