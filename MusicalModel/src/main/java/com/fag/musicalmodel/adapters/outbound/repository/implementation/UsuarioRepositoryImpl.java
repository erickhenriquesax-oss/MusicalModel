package com.fag.musicalmodel.adapters.outbound.repository.implementation;

import com.fag.musicalmodel.adapters.outbound.entities.JpaUsuarioEntity;
import com.fag.musicalmodel.adapters.outbound.repository.JpaUsuarioRepository;
import com.fag.musicalmodel.domain.usuario.Usuario;
import com.fag.musicalmodel.domain.usuario.UsuarioRepository;
import com.fag.musicalmodel.util.mappers.UsuarioMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public class UsuarioRepositoryImpl implements UsuarioRepository {

    @Autowired
    private JpaUsuarioRepository jpaUsuarioRepository;

    @Override
    public Usuario saveUsuario(Usuario usuario) {
        JpaUsuarioEntity usuarioEntity = UsuarioMapper.toEntity(usuario);
        return UsuarioMapper.toDomain(jpaUsuarioRepository.save(usuarioEntity));
    }

    @Override
    public List<Usuario> findAll() {
        return jpaUsuarioRepository.findAll().stream().map(UsuarioMapper::toDomain).toList();
    }

    @Override
    public Optional<Usuario> findById(Long id) {
        return jpaUsuarioRepository.findById(id)
                .map(UsuarioMapper::toDomain);
    }

    @Override
    public void deleteById(Long id) {
        jpaUsuarioRepository.deleteById(id);
        jpaUsuarioRepository.flush();
    }

    @Override
    public Optional<Usuario> findByEmail(String email) {
        return jpaUsuarioRepository.findByEmail(email).map(UsuarioMapper::toDomain);
    }
}
