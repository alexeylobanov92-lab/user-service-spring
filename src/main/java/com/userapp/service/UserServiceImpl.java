package com.userapp.service;

import com.userapp.dto.UserRequest;
import com.userapp.dto.UserResponse;
import com.userapp.entity.User;
import com.userapp.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserResponse createUser(UserRequest request) {
        if (request.getName() == null || request.getName().isBlank())
            throw new IllegalArgumentException("Имя не может быть пустым");
        if (request.getEmail() == null || request.getEmail().isBlank())
            throw new IllegalArgumentException("Email не может быть пустым");
        if (request.getAge() == null || request.getAge() < 18 || request.getAge() > 120)
            throw new IllegalArgumentException("Возраст должен быть от 18 до 120");

        User user = new User(request.getName().trim(),
                request.getEmail().trim().toLowerCase(),
                request.getAge());
        user = userRepository.save(user);
        return toResponse(user);
    }

    @Override
    public UserResponse getUserById(Integer id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));
        return toResponse(user);
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponse updateUser(Integer id, UserRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        if (request.getName() != null && !request.getName().isBlank())
            user.setName(request.getName().trim());
        if (request.getEmail() != null && !request.getEmail().isBlank())
            user.setEmail(request.getEmail().trim().toLowerCase());
        if (request.getAge() != null && request.getAge() >= 18 && request.getAge() <= 120)
            user.setAge(request.getAge());

        userRepository.save(user);
        return toResponse(user);
    }

    @Override
    public void deleteUser(Integer id) {
        if (!userRepository.existsById(id))
            throw new RuntimeException("Пользователь не найден");
        userRepository.deleteById(id);
    }

    private UserResponse toResponse(User user) {
        return new UserResponse(user.getId(),
                user.getName(),
                user.getEmail(),
                user.getAge(),
                user.getCreatedAt());
    }
}