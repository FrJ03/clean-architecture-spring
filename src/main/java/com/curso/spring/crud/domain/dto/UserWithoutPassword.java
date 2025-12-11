package com.curso.spring.crud.domain.dto;

public class UserWithoutPassword {
    private Long id;
    private String username;
    private boolean isAdmin;

    public UserWithoutPassword() {
    }

    public UserWithoutPassword(Long id, String username, boolean isAdmin) {
        this.id = id;
        this.username = username;
        this.isAdmin = isAdmin;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public boolean isAdmin() {
        return isAdmin;
    }
}
