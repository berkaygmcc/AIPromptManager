package com.aipromptmanager.backend.dto;

import java.time.LocalDateTime;

public class UserResponse {

    private int id;
    private String username;
    private String email;
    private LocalDateTime createdAt;

    public UserResponse(int id, String username, String email, LocalDateTime createdAt){
        this.id = id;
        this.username = username;
        this.email = email;
        this.createdAt = createdAt;
    }

    public int getId(){
        return this.id;
    }

    public String getUsername(){
        return this.username;
    }

    public String getEmail(){
        return this.email;
    }

    public LocalDateTime getCreatedAt(){
        return this.createdAt;
    }

}
