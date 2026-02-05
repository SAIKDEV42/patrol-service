package com.copmap.patrol_service.web.dto;

import com.copmap.patrol_service.domain.entity.Role;

public class CreateUserRequest {
    private String name;
    private Role role;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
