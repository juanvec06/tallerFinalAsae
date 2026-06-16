package com.bezkoder.spring.login.fachada.mappers;

import com.bezkoder.spring.login.capaAccesoDatos.entidades.ERole;
import com.bezkoder.spring.login.fachada.DTOs.request.RoleType;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public final class RoleMapper {
    private RoleMapper() {
    }

    public static ERole toEntity(RoleType roleType) {
        if (roleType == null) {
            return null;
        }
        return switch (roleType) {
            case admin -> ERole.ROLE_ADMIN;
            case mod -> ERole.ROLE_MODERATOR;
            case user -> ERole.ROLE_USER;
        };
    }

    public static Set<ERole> toEntityRoles(Set<RoleType> roles) {
        if (roles == null || roles.isEmpty()) {
            return Set.of(ERole.ROLE_USER);
        }

        Set<ERole> mapped = roles.stream()
            .map(RoleMapper::toEntity)
            .filter(Objects::nonNull)
            .collect(Collectors.toSet());

        return mapped.isEmpty() ? Set.of(ERole.ROLE_USER) : mapped;
    }
}
