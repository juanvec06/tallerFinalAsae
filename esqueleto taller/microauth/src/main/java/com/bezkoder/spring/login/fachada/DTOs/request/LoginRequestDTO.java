package com.bezkoder.spring.login.fachada.DTOs.request;


import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor
public class LoginRequestDTO {
    @NotBlank(message = "Username is required")
    private String username;
    @NotBlank(message = "Password is required")
    private String password;
}
