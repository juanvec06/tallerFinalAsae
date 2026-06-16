package com.bezkoder.spring.login.fachada;

import com.bezkoder.spring.login.fachada.DTOs.request.SignupRequestDTO;
import com.bezkoder.spring.login.fachada.DTOs.request.LoginRequestDTO;
import com.bezkoder.spring.login.fachada.DTOs.request.ChangePassworRequestdDTO;
import com.bezkoder.spring.login.fachada.DTOs.response.MessageResponseDTO;

public interface AuthInt {
    
    MessageResponseDTO registerUser(SignupRequestDTO signUpRequest);
    
    String signInAndGetCustomToken(LoginRequestDTO loginRequest);
    
    void changePassword(Long userId, ChangePassworRequestdDTO dto);
    
    void deleteUser(Long userId);
    
    void revokeUserRefreshTokens(Long userId);
}
