package com.userapp.service;

import com.userapp.dto.UserRequest;
import com.userapp.dto.UserResponse;
import java.util.List;

public interface UserService {
    UserResponse createUser(UserRequest request);
    UserResponse getUserById(Integer id);
    List<UserResponse> getAllUsers();
    UserResponse updateUser(Integer id, UserRequest request);
    void deleteUser(Integer id);
}