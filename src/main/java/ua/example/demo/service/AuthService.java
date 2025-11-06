package ua.example.demo.service;

import ua.example.demo.dto.AuthResponse;
import ua.example.demo.dto.LoginRequest;
import ua.example.demo.dto.RegistrationRequest;

public interface AuthService {
    AuthResponse register(RegistrationRequest request);
    AuthResponse login(LoginRequest request);
}
