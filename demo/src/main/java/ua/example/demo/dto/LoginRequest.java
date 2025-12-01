package ua.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {

    @NotBlank(message = "Username є обов'язковим полем")
    private String username;

    @NotBlank(message = "Password є обов'язковим полем")
    private String password;
}
