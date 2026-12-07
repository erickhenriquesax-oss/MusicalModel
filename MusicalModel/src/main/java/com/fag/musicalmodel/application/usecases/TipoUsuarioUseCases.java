package com.fag.musicalmodel.application.usecases;

import com.fag.musicalmodel.domain.tipoUsuario.UserRole;

import java.util.List;

public interface TipoUsuarioUseCases {

    List<UserRole> findAll();
    void deleteById(Long id);
}
