package com.bezkoder.spring.login.capaAccesoDatos.repositorios;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bezkoder.spring.login.capaAccesoDatos.entidades.ERole;
import com.bezkoder.spring.login.capaAccesoDatos.entidades.Role;

@Repository
public interface RoleRepository extends JpaRepository<Role, Integer> {
  Optional<Role> findByName(ERole name);
}
