package com.curso.spring.crud.application;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.curso.spring.crud.domain.dto.UserWithoutPassword;
import com.curso.spring.crud.domain.dto.responses.GetAllUsersResponse;
import com.curso.spring.crud.domain.model.Role;
import com.curso.spring.crud.domain.services.UserService;

@Component
public class GetAllUsersUseCase implements UseCase<GetAllUsersResponse> {
    
    @Autowired
    private UserService userService;

    @Override
    public GetAllUsersResponse with() {
        return new GetAllUsersResponse(
            userService.findAll().stream()
                .map(user -> new UserWithoutPassword(
                    user.getId(),
                    user.getUsername(),
                    user.getRoles().contains(Role.ADMIN)
                ))
                .toList()
        );
    }
}