package com.fag.musicalmodel.domain.usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository {
    Usuario saveUsuario(Usuario usuario);
    List<Usuario> findAll();
    Optional<Usuario> findById(Long id);
    void deleteById(Long id);
    Optional<Usuario> findByEmail(String email);
}
