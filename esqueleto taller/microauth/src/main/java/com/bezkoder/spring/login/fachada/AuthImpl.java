package com.bezkoder.spring.login.fachada;

import com.bezkoder.spring.login.capaAccesoDatos.entidades.ERole;
import com.bezkoder.spring.login.capaAccesoDatos.entidades.Role;
import com.bezkoder.spring.login.capaAccesoDatos.entidades.User;
import com.bezkoder.spring.login.capaAccesoDatos.repositorios.RoleRepository;
import com.bezkoder.spring.login.capaAccesoDatos.repositorios.UserRepository;
import com.bezkoder.spring.login.controladorExcepciones.excepcionesPropias.EntidadYaExisteException;
import com.bezkoder.spring.login.fachada.DTOs.request.ChangePassworRequestdDTO;
import com.bezkoder.spring.login.fachada.DTOs.request.LoginRequestDTO;
import com.bezkoder.spring.login.fachada.DTOs.request.SignupRequestDTO;
import com.bezkoder.spring.login.fachada.DTOs.response.MessageResponseDTO;
import com.bezkoder.spring.login.fachada.mappers.RoleMapper;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

@Service
public class AuthImpl implements AuthInt {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    private BCrypt encoder = new BCrypt();

    public AuthImpl(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    public MessageResponseDTO registerUser(SignupRequestDTO signUpRequest) {
        // Validacion de que no exista un usuario con el mismo username o email
        if (userRepository.existsByUsername(signUpRequest.getUsername())) {
            throw new EntidadYaExisteException("El nombre de usuario '" + signUpRequest.getUsername() + "' ya está en uso.");
        }
        if (userRepository.existsByEmail(signUpRequest.getEmail())) {
            throw new EntidadYaExisteException("El correo '" + signUpRequest.getEmail() + "' ya está registrado.");
        }
        // Crear nuevo usuario con la información del DTO
        User user = new User();
        user.setUsername(signUpRequest.getUsername());
        user.setEmail(signUpRequest.getEmail());
        user.setPassword(encoder.hashpw(signUpRequest.getPassword(), BCrypt.gensalt()));
        Set<ERole> roleEnums = RoleMapper.toEntityRoles(signUpRequest.getRole());
        Set<Role> roles = roleEnums.stream()
            .map(role -> roleRepository.findByName(role)
                .orElseThrow(() -> new RuntimeException("Error: Role not found.")))
            .collect(Collectors.toSet());
        user.setRoles(roles);
        userRepository.save(user);
        return new MessageResponseDTO("User '" + signUpRequest.getUsername() + "' registered successfully!");
    }

    @Override
    public String signInAndGetCustomToken(LoginRequestDTO loginRequest) {
        // Buscar usuario en base de datos
        User user = userRepository.findByUsername(loginRequest.getUsername())
                .orElseThrow(() -> new RuntimeException("Error: User not found."));
        // Verificar contraseña usando encoder (BCrypt)
        if (!encoder.checkpw(loginRequest.getPassword(), user.getPassword())) {
            throw new RuntimeException("Error: Invalid password.");
        }
        // Si es correcto, generar un token JWT personalizado con la información del usuario
        String uid = user.getId().toString(); // Usar ID del usuario como UID para Firebase
        try{
            String customToken = this.generateCustomToken(user, uid);
            return customToken;
        } catch (FirebaseAuthException e) {
            throw new RuntimeException("Error creating custom token: " + e.getMessage());
        }
    }

    @Override
    public void changePassword(Long userId, ChangePassworRequestdDTO dto) {
        if (dto == null || dto.getCurrentPassword() == null || dto.getNewPassword() == null) {
            throw new RuntimeException("Error: Password data is required.");
        }

        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("Error: User not found."));

        if (!encoder.checkpw(dto.getCurrentPassword(), user.getPassword())) {
            throw new RuntimeException("Error: Current password is invalid.");
        }

        if (dto.getCurrentPassword().equals(dto.getNewPassword())) {
            throw new RuntimeException("Error: New password must be different.");
        }

        user.setPassword(encoder.hashpw(dto.getNewPassword(), BCrypt.gensalt()));
        userRepository.save(user);

        try {
            FirebaseAuth.getInstance().revokeRefreshTokens(user.getId().toString());
        } catch (FirebaseAuthException e) {
            throw new RuntimeException("Error revoking refresh tokens: " + e.getMessage());
        }
    }

    @Override
    public void deleteUser(Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("Error: User not found."));

        try {
            FirebaseAuth.getInstance().deleteUser(user.getId().toString());
        } catch (FirebaseAuthException e) {
            throw new RuntimeException("Error deleting Firebase user: " + e.getMessage());
        }

        userRepository.delete(user);
    }

    @Override
    public void revokeUserRefreshTokens(Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("Error: User not found."));

        try {
            FirebaseAuth.getInstance().revokeRefreshTokens(user.getId().toString());
        } catch (FirebaseAuthException e) {
            throw new RuntimeException("Error revoking refresh tokens: " + e.getMessage());
        }
    }

    private String generateCustomToken(User user, String uid) throws FirebaseAuthException
    {
        Map<String, Object> claims = Map.of(
            "roles", user.getRoles().stream()
                    .map(role -> role.getName().name())
                    .collect(Collectors.toList()),
            "db_id", uid
        );
        return FirebaseAuth.getInstance().createCustomToken(uid, claims);
    }
}
