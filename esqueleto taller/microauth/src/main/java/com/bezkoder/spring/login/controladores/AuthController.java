package com.bezkoder.spring.login.controladores;

import jakarta.validation.Valid;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.bezkoder.spring.login.fachada.AuthInt;
import com.bezkoder.spring.login.fachada.DTOs.request.ChangePassworRequestdDTO;
import com.bezkoder.spring.login.fachada.DTOs.request.LoginRequestDTO;
import com.bezkoder.spring.login.fachada.DTOs.request.SignupRequestDTO;
import com.bezkoder.spring.login.fachada.DTOs.response.MessageResponseDTO;


// CORS lo gestiona exclusivamente el API Gateway (ver application.properties del gateway);
// los microservicios detras del gateway no deben emitir cabeceras CORS para evitar duplicados.
@RestController
@RequestMapping("/api/auth")
public class AuthController {  

  @Autowired
  private AuthInt objFachada;

  @PostMapping("/user")
  public ResponseEntity<MessageResponseDTO> registerUser(@Valid @RequestBody SignupRequestDTO signUpRequest) {    
    MessageResponseDTO objMessageResponse=this.objFachada.registerUser(signUpRequest);   
    ResponseEntity<MessageResponseDTO> objRespuesta= new ResponseEntity<MessageResponseDTO>(objMessageResponse,HttpStatus.CREATED);
    return objRespuesta;
  }

  @PostMapping("/authen")
  public ResponseEntity<MessageResponseDTO> signInAndGetCustomToken(@Valid @RequestBody LoginRequestDTO loginRequest) {
    String customToken= this.objFachada.signInAndGetCustomToken(loginRequest);
    MessageResponseDTO objMessageResponse= new MessageResponseDTO("Inicio de sesión exitoso. CustomToken obtenido", customToken);
    ResponseEntity<MessageResponseDTO> objRespuesta= new ResponseEntity<MessageResponseDTO>(objMessageResponse,HttpStatus.OK);
    return objRespuesta; 
  }

  @PutMapping("/password/{userId}")
  public ResponseEntity<Map<String, String>> changePassword(@PathVariable Long userId, @RequestBody ChangePassworRequestdDTO dto) {
    this.objFachada.changePassword(userId, dto);
    return ResponseEntity.ok(Map.of("message", "Contraseña cambiada exitosamente. El usuario deberá iniciar sesión nuevamente para obtener otro CustomToken."));
  }

  @DeleteMapping("/users/{userId}")
    public ResponseEntity<Map> deleteUser(@PathVariable Long userId) {
      this.objFachada.deleteUser(userId);
      return ResponseEntity.ok(Map.of("message", "Usuario eliminado exitosamente del sistema y de firebase."));
    }

  @PostMapping("/revoke-session/{userId}") 
  public ResponseEntity<Map> revokeRefreshSession(@PathVariable Long userId) {      
    this.objFachada.revokeUserRefreshTokens(userId);          
    return ResponseEntity.ok(Map.of("message", "Refresh Token eliminado exitosamente de firebase. El usuario deberá iniciar sesión nuevamente para obtener otro CustomToken."));
  }

}

