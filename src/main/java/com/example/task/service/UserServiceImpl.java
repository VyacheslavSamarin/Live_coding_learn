package com.example.task.service;

import com.example.task.config.JwtUtils;
import com.example.task.dto.AuthResponse;
import com.example.task.dto.LoginRequest;
import com.example.task.dto.RegisterRequest;
import com.example.task.mapper.UserMapper;
import com.example.task.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final JwtUtils jwtUtils;

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final UserMapper userMapper;


    @Override
    public AuthResponse login(LoginRequest loginRequest) {
        return null;
    }

    @Override
    public AuthResponse register(RegisterRequest registerRequest) {
        return null;
    }
}
