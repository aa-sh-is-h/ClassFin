package com.classfin.dto.response;

import com.classfin.enums.UserRole;

public class CurrentUserResponse {

    private String username;
    private UserRole role;

    public CurrentUserResponse(String username, UserRole role){
        this.username=username;
        this.role=role;
    }

    public String getUsername() {
        return username;
    }

    public UserRole getRole() {
        return role;
    }
}
