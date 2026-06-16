package com.bezkoder.spring.login.fachada.DTOs.response;

import lombok.Data;

@Data
public class MessageResponseDTO {
    private String message;
    private String token;
    public MessageResponseDTO(String message) {
        this.message = message;
    }
    public MessageResponseDTO(String message, String token) {
        this.message = message;
        this.token = token;
    }
}
