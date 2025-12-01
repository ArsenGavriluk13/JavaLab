package ua.example.demo.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class TokenServiceTest {
    private final TokenService tokenService = new TokenService();

    @Test
    void testGenerateAndValidateToken() {
        String username = "testUser";
        String token = tokenService.generateToken(username);

        Assertions.assertNotNull(token);
        Assertions.assertTrue(tokenService.validateToken(token));
        Assertions.assertEquals(username, tokenService.getUsernameFromToken(token));
    }

    @Test
    void testInvalidateToken() {
        String token = tokenService.generateToken("userLogout");
        tokenService.invalidateToken(token);
        Assertions.assertFalse(tokenService.validateToken(token));
    }
}