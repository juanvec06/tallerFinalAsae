package com.bezkoder.spring.login.capaAccesoDatos;

import com.bezkoder.spring.login.capaAccesoDatos.entidades.ERole;
import com.bezkoder.spring.login.capaAccesoDatos.entidades.Role;
import com.bezkoder.spring.login.capaAccesoDatos.repositorios.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Garantiza que los tres roles base existan en la base de datos al arrancar la
 * aplicación. Es idempotente: solo inserta el rol si todavía no está presente,
 * por lo que es seguro ejecutarlo en cada inicio sin duplicar registros.
 */
@Component
public class RoleDataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;

    public RoleDataInitializer(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public void run(String... args) {
        for (ERole role : ERole.values()) {
            if (roleRepository.findByName(role).isEmpty()) {
                roleRepository.save(new Role(role));
            }
        }
    }
}
