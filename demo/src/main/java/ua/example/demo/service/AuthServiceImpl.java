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
    private final TokenService tokenService;

    public AuthServiceImpl(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    @Override
    public AuthResponse register(RegistrationRequest request) {
        log.info("Реєстрація: {}", request.getUsername());
        String token = tokenService.generateToken(request.getUsername());
        return new AuthResponse("Реєстрація успішна", Map.of("accessToken", token));
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        log.info("Вхід: {}", request.getUsername());
        String token = tokenService.generateToken(request.getUsername());
        return new AuthResponse("Вхід успішний", Map.of("accessToken", token));
    }
}