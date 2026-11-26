package com.fag.musicalmodel.application.service;


import com.fag.musicalmodel.infrastructure.config.exception.ResourceNotFoundException;
import com.fag.musicalmodel.domain.tipoUsuario.TipoUsuarioResponseDTO;
import com.fag.musicalmodel.adapters.outbound.repository.TipoUsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TipoUsuarioService {

    private final TipoUsuarioRepository tipoUsuarioRepository;

    public TipoUsuarioService(TipoUsuarioRepository tipoUsuarioRepository) {
        this.tipoUsuarioRepository = tipoUsuarioRepository;
    }

    @Cacheable(value = "tipousuario")
    @Transactional
    public List<TipoUsuarioResponseDTO> getAllTipoUsuario(){
        return tipoUsuarioRepository.findAll().stream().map(TipoUsuarioResponseDTO::new).toList();
    }

    @CacheEvict(value = "tipousuario", allEntries = true)
    @Transactional
    public void deleteTipoUsuario(Long id){
        if (!tipoUsuarioRepository.existsById(id)) {
            throw new ResourceNotFoundException("Tipo de usuário não encontrado: " + id);
        }
        tipoUsuarioRepository.deleteById(id);
        tipoUsuarioRepository.flush();
    }
}
