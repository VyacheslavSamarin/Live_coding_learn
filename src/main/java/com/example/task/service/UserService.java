package com.example.task.service;

import com.example.task.dto.AuthResponse;
import com.example.task.dto.LoginRequest;
import com.example.task.dto.RegisterRequest;

public interface UserService {

    AuthResponse login(LoginRequest loginRequest);

    AuthResponse register(RegisterRequest registerRequest);
}
