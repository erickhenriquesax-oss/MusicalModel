package com.fag.musicalmodel.domain.usuario;

import com.fag.musicalmodel.infrastructure.config.JWTUserData;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository {
    Usuario saveUsuario(Usuario usuario);
    List<Usuario> findAll();
    Optional<Usuario> findById(Long id);
    void deleteById(Long id);
}
