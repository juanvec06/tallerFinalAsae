package com.bezkoder.spring.login.componenteDeSeguridad;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig { 
  
  @Bean
  public PasswordEncoder newPasswordEncoder() {
    return new BCryptPasswordEncoder();
  }

  @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // 1. Deshabilitar CSRF (Crucial para APIs REST sin estado)
            .csrf(csrf -> csrf.disable())
            
            // 2. Configurar la política de sesión como STATELESS (Sin estado)
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            
            // 3. Definir las reglas de autorización
            .authorizeHttpRequests(auth -> auth
                
                // Rutas Públicas: Permiten acceso sin autenticación (registro y login)
                .requestMatchers("/api/auth/user", "/api/auth/authen").permitAll() 
                
                // **Opcional:** Si deseas que el resto de los endpoints estén protegidos localmente
                // .anyRequest().authenticated()
                
                // Si quieres que el resto de las rutas del Microservicio de Auth también sean públicas 
                // para ser protegidas ÚNICAMENTE por el API Gateway:
                .anyRequest().permitAll()
            );

        // Si usaras un filtro de verificación de Firebase ID Token, iría aquí:
        // .addFilterBefore(firebaseTokenFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

}
