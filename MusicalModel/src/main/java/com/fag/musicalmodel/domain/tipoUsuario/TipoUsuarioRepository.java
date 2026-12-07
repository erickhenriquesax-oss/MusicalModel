package com.fag.musicalmodel.domain.tipoUsuario;

import java.util.List;

public interface TipoUsuarioRepository {
    List<UserRole> findAll();
    boolean existsById(Long id);
    void deleteById(Long id);
}
