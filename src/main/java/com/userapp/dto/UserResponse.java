package com.userapp.dto;

import java.time.LocalDateTime;

public class UserResponse {
    private Integer id;
    private String name;
    private String email;
    private Integer age;
    private LocalDateTime createdAt;

    public UserResponse(Integer id, String name, String email, Integer age, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
        this.createdAt = createdAt;
    }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public Integer getAge() { return age; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}