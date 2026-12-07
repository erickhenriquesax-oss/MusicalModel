package com.fag.musicalmodel.application.service;

import com.fag.musicalmodel.application.usecases.TipoUsuarioUseCases;
import com.fag.musicalmodel.domain.tipoUsuario.TipoUsuarioRepository;
import com.fag.musicalmodel.domain.tipoUsuario.UserRole;
import com.fag.musicalmodel.infrastructure.exception.ResourceNotFoundException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TipoUsuarioService implements TipoUsuarioUseCases {

    private final TipoUsuarioRepository tipoUsuarioRepository;

    public TipoUsuarioService(TipoUsuarioRepository tipoUsuarioRepository) {
        this.tipoUsuarioRepository = tipoUsuarioRepository;
    }

    @Override
    @Cacheable(value = "tipousuario")
    @Transactional(readOnly = true)
    public List<UserRole> findAll() {
        return tipoUsuarioRepository.findAll();
    }

    @Override
    @CacheEvict(value = "tipousuario", allEntries = true)
    @Transactional
    public void deleteById(Long id) {
        if (!tipoUsuarioRepository.existsById(id)) {
            throw new ResourceNotFoundException("Tipo de usuário não encontrado: " + id);
        }
        tipoUsuarioRepository.deleteById(id);
    }
}
