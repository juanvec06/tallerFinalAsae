package co.edu.unicauca.productos.componenteObtenerRoles;

import java.io.IOException;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {
    private final obtenerRoles rolesFilter;

    public SecurityConfig(obtenerRoles rolesFilter) {
        this.rolesFilter = rolesFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
            .exceptionHandling(handling -> handling
                .accessDeniedHandler((request, response, ex) -> writePlain(response,
                    HttpStatus.FORBIDDEN,
                    "Acceso denegado: no tienes los roles requeridos."))
                .authenticationEntryPoint((request, response, ex) -> writePlain(response,
                    HttpStatus.UNAUTHORIZED,
                    "Acceso denegado: autenticacion requerida."))
            )
            .addFilterBefore(rolesFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    private void writePlain(jakarta.servlet.http.HttpServletResponse response,
            HttpStatus status,
            String message) throws IOException {
        response.setStatus(status.value());
        response.setContentType(MediaType.TEXT_PLAIN_VALUE);
        response.getWriter().write(message);
    }
}
