package com.fag.musicalmodel.adapters.outbound.repository.implementation;

import com.fag.musicalmodel.adapters.outbound.entities.JpaTipoUsuarioEntity;
import com.fag.musicalmodel.adapters.outbound.repository.JpaTipoUsuarioRepository;
import com.fag.musicalmodel.domain.tipoUsuario.TipoUsuarioRepository;
import com.fag.musicalmodel.domain.tipoUsuario.UserRole;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TipoUsuarioRepositoryImpl implements TipoUsuarioRepository {

    @Autowired
    private JpaTipoUsuarioRepository jpaTipoUsuarioRepository;

    @Override
    public List<UserRole> findAll() {
        return jpaTipoUsuarioRepository.findAll().stream().map(JpaTipoUsuarioEntity::toUserRole).toList();
    }

    @Override
    public boolean existsById(Long id) {
        return jpaTipoUsuarioRepository.existsById(id);
    }

    @Override
    public void deleteById(Long id) {
        jpaTipoUsuarioRepository.deleteById(id);
        jpaTipoUsuarioRepository.flush();
    }
}
