package com.hamidi.user.service;

import com.hamidi.user.dto.UserMapper;
import com.hamidi.user.dto.UserRequest;
import com.hamidi.user.dto.UserResponse;
import com.hamidi.user.model.User;
import com.hamidi.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;
    private final UserMapper mapper;

    public UserResponse getUserById(Long userId) {
        User user = repository.findById(userId).orElseThrow(
                () -> new RuntimeException(String.format("User with id %d not found", userId))
        );
        return mapper.toUserResponse(user);
    }

    public UserResponse registerUser(UserRequest request) {
        User user = mapper.toUser(request);
        User savedUser = repository.save(user);
        return mapper.toUserResponse(savedUser);
    }

    public List<UserResponse> getAllUsers() {
        List<User> users = repository.findAll();
        return users.stream().map(mapper::toUserResponse).toList();
    }

    public Boolean existsByUserId(Long userId) {
        return repository.existsById(userId);
    }
}
