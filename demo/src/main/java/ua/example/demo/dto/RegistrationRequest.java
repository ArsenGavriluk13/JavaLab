package ua.example.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class RegistrationRequest {

    @NotBlank(message = "Username є обов'язковим полем")
    @Size(min = 3, max = 20, message = "Username має бути від 3 до 20 символів")
    private String username;

    @NotBlank(message = "Password є обов'язковим полем")
    @Size(min = 6, message = "Пароль має містити щонайменше 6 символів")
    private String password;

    @NotBlank(message = "Email є обов'язковим полем")
    @Email(message = "Email має бути коректним")
    private String email;

    @NotNull(message = "Birthday є обов'язковим полем")
    private LocalDate birthday;

    private String phoneNumber;
}