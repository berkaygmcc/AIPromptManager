package com.aipromptmanager.backend.model;

import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;

public class User {

    private int id;
    private String username;
    private String email;
    private String hashPassword;
    private LocalDateTime createdAt;

    public User(String username, String email, String hashPassword){
        this.username = username;
        this.email = email;
        this.hashPassword = hashPassword;
    }

    public User(int id, String username, String email, String hashPassword, LocalDateTime createdAt){
        this.id = id;
        this.username = username;
        this.email = email;
        this.hashPassword = hashPassword;
        this.createdAt = createdAt;
    }

    public int getId() {
        return this.id;
    }
    public String getUsername(){
        return this.username;
    }
    public String getEmail(){
        return this.email;
    }
    public String getHashPassword(){
        return this.hashPassword;
    }
    public LocalDateTime getCreatedAt(){
        return this.createdAt;
    }

    public void setUsername(String username) {
        this.username = username;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public void setHashPassword(String hashPassword){
        this.hashPassword = hashPassword;
    }
}
