package com.example.portfolio2.service;

import com.example.portfolio2.domain.entity.User;
import com.example.portfolio2.dto.user.UserCreateRequest;
import com.example.portfolio2.dto.user.UserResponse;
import com.example.portfolio2.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse signup(UserCreateRequest request) {
        String encodedPassword = passwordEncoder.encode(request.getPassword());
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(encodedPassword);
        user.setGender(request.getGender());

        User saved = userRepository.save(user);
        return new UserResponse(saved.getId(), saved.getUsername(), saved.getEmail());
    }

    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}


