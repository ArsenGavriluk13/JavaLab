package ua.example.demo.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ua.example.demo.annotation.RequiresAuth;
import ua.example.demo.dto.AuthResponse;
import ua.example.demo.service.TokenService;
import java.util.Map;

@RestController
@RequestMapping("/api/token")
public class TokenController {
    private final TokenService tokenService;

    public TokenController(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    @PostMapping("/refresh")
    @RequiresAuth
    public ResponseEntity<AuthResponse> refresh(HttpServletRequest request) {
        String oldToken = request.getHeader("Authorization").substring(7);
        String username = (String) request.getAttribute("username");

        tokenService.invalidateToken(oldToken);
        String newToken = tokenService.generateToken(username);

        return ResponseEntity.ok(new AuthResponse("Токен оновлено", Map.of("accessToken", newToken)));
    }

    @PostMapping("/logout")
    @RequiresAuth
    public ResponseEntity<String> logout(HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        tokenService.invalidateToken(token);
        return ResponseEntity.ok("Ви успішно вийшли");
    }
}