package com.fag.musicalmodel.application.service;


import com.fag.musicalmodel.infrastructure.exception.ResourceNotFoundException;
import com.fag.musicalmodel.domain.tipoUsuario.TipoUsuarioResponseDTO;
import com.fag.musicalmodel.adapters.outbound.repository.JpaTipoUsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TipoUsuarioService {

    private final JpaTipoUsuarioRepository jpaTipoUsuarioRepository;

    public TipoUsuarioService(JpaTipoUsuarioRepository jpaTipoUsuarioRepository) {
        this.jpaTipoUsuarioRepository = jpaTipoUsuarioRepository;
    }

    @Cacheable(value = "tipousuario")
    @Transactional
    public List<TipoUsuarioResponseDTO> getAllTipoUsuario(){
        return jpaTipoUsuarioRepository.findAll().stream().map(TipoUsuarioResponseDTO::new).toList();
    }

    @CacheEvict(value = "tipousuario", allEntries = true)
    @Transactional
    public void deleteTipoUsuario(Long id){
        if (!jpaTipoUsuarioRepository.existsById(id)) {
            throw new ResourceNotFoundException("Tipo de usuário não encontrado: " + id);
        }
        jpaTipoUsuarioRepository.deleteById(id);
        jpaTipoUsuarioRepository.flush();
    }
}
