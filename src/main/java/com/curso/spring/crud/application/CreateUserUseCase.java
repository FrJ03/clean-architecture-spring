package com.curso.spring.crud.application;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.curso.spring.crud.domain.dto.requests.CreateUserRequest;
import com.curso.spring.crud.domain.dto.responses.CreateUserResponse;
import com.curso.spring.crud.domain.model.Role;
import com.curso.spring.crud.domain.model.User;
import com.curso.spring.crud.domain.services.UserService;

@Component
public class CreateUserUseCase implements UseCaseWithRequest<CreateUserRequest, CreateUserResponse> {

    @Autowired
    private UserService userService;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public CreateUserResponse with(CreateUserRequest request) {
        User user = new User(
            null,
            request.getUsername(),
            passwordEncoder.encode(request.getPassword())
        );

        user.getRoles().add(Role.USER);

        if(request.isAdmin()) {
            user.getRoles().add(Role.ADMIN);
        }

        Optional<User> createdUser = userService.save(user);

        return createdUser.isPresent()
            ? new CreateUserResponse(createdUser.get().getId())
            : new CreateUserResponse(null);
    }
}
