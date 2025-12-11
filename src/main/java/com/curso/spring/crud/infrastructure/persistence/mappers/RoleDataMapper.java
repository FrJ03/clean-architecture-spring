package com.curso.spring.crud.infrastructure.persistence.mappers;

import org.springframework.stereotype.Component;

import com.curso.spring.crud.domain.model.Role;
import com.curso.spring.crud.infrastructure.persistence.entities.RoleEntity;

@Component
public class RoleDataMapper implements DataMapper<Role, RoleEntity> {

    @Override
    public RoleEntity fromModel(Role model) {
        RoleEntity role = new RoleEntity();
        role.setName("ROLE_" + model.name());

        return role;
    }

    @Override
    public Role toModel(RoleEntity entity) {
        return Role.valueOf(entity.getName().replace("ROLE_", ""));
    }
    
}
