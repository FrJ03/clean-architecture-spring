package com.curso.spring.crud.domain.dto.responses;

import java.util.List;

import com.curso.spring.crud.domain.dto.UserWithoutPassword;

public class GetAllUsersResponse {
    private List<UserWithoutPassword> userList;

    public GetAllUsersResponse() {
    }

    public GetAllUsersResponse(List<UserWithoutPassword> userList) {
        this.userList = userList;
    }

    public List<UserWithoutPassword> getUserList() {
        return userList;
    }
}
