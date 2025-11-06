package ua.example.demo.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import ua.example.demo.dto.AuthResponse;
import ua.example.demo.dto.LoginRequest;
import ua.example.demo.dto.RegistrationRequest;

import java.util.Map;

@Service
public class AuthServiceImpl implements AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthServiceImpl.class);

    @Override
    public AuthResponse register(RegistrationRequest request) {
        log.info("Отримано запит на реєстрацію нового користувача: {}", request.getUsername());
        log.info("Email: {}", request.getEmail());
        log.info("Телефон: {}", request.getPhoneNumber() != null ? request.getPhoneNumber() : "не надано");
        Map<String, Object> mockData = Map.of(
                "userId", 123L,
                "username", request.getUsername(),
                "status", "REGISTERED"
        );

        log.info("Користувач {} успішно зареєстрований (mock).", request.getUsername());
        return new AuthResponse("Реєстрація успішна!", mockData);
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        log.info("Отримано запит на авторизацію від користувача: {}", request.getUsername());

        Map<String, Object> mockData = Map.of(
                "username", request.getUsername(),
                "token", "mock-jwt-token-for-" + request.getUsername()
        );

        log.info("Користувач {} успішно авторизований (mock).", request.getUsername());
        return new AuthResponse("Авторизація успішна!", mockData);
    }
}