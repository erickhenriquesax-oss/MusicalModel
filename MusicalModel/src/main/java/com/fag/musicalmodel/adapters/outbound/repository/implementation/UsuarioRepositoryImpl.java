package com.fag.musicalmodel.adapters.outbound.repository.implementation;

import com.fag.musicalmodel.adapters.outbound.entities.JpaInstrumentoEntity;
import com.fag.musicalmodel.adapters.outbound.entities.JpaUsuarioEntity;
import com.fag.musicalmodel.adapters.outbound.repository.JpaInstrumentoRepository;
import com.fag.musicalmodel.adapters.outbound.repository.JpaUsuarioRepository;
import com.fag.musicalmodel.domain.instrumento.Instrumento;
import com.fag.musicalmodel.domain.usuario.Usuario;
import com.fag.musicalmodel.domain.usuario.UsuarioRepository;
import com.fag.musicalmodel.domain.usuario.UsuarioRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public class UsuarioRepositoryImpl implements UsuarioRepository {

    @Autowired
    private JpaUsuarioRepository jpaUsuarioRepository;

    @Autowired
    private JpaInstrumentoRepository jpaInstrumentoRepository;

    @Override
    public Usuario saveUsuario(Usuario usuario) {
        JpaUsuarioEntity usuarioEntity = new JpaUsuarioEntity(usuario);
        if (usuario.getInstrumento() != null) {
            usuarioEntity.setInstrumento(jpaInstrumentoRepository.getReferenceById(usuario.getInstrumento().getIdInstrumento()));
        }
        return toDomain(jpaUsuarioRepository.save(usuarioEntity));
    }

    @Override
    public List<Usuario> findAll() {
        return jpaUsuarioRepository.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public Optional<Usuario> findById(Long id) {
        return jpaUsuarioRepository.findById(id)
                .map(this::toDomain);
    }

    @Override
    public void deleteById(Long id) {
        jpaUsuarioRepository.deleteById(id);
        return;
    }


    private Usuario toDomain(JpaUsuarioEntity entity) {
        return new Usuario(
                entity.getIdUsuario(),
                entity.getNome(),
                entity.getEmail(),
                entity.getCpf(),
                entity.getSenha(),
                entity.isAtivo(),
                entity.getCep(),
                entity.getEndereco(),
                entity.getNumero(),
                entity.getComplemento(),
                entity.getTelefone(),
                entity.isAssinatura(),
                entity.getHoras_estudadas(),
                entity.getUserRole(),
                toDomain(entity.getInstrumento())
        );
    }

    private Instrumento toDomain(JpaInstrumentoEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Instrumento(entity.getIdInstrumento(), entity.getNome(), entity.getDescricao());
    }
}
