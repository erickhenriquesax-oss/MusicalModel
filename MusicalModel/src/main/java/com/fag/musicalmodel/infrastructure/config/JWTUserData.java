package com.fag.musicalmodel.infrastructure.config;

import com.fag.musicalmodel.domain.tipoUsuario.UserRole;
import lombok.Builder;

@Builder
public record JWTUserData(Long userId, String email, String role) {

    public boolean isAdmin() {
        return UserRole.ADMIN.getAuthority().equals(role);
    }
}
