package com.fag.musicalmodel.application.service;

import com.fag.musicalmodel.infrastructure.config.JWTUserData;
import com.fag.musicalmodel.domain.usuario.UsuarioRequestDTO;
import com.fag.musicalmodel.domain.tipoUsuario.UserRole;
import com.fag.musicalmodel.infrastructure.exception.BusinessException;
import com.fag.musicalmodel.infrastructure.exception.ResourceNotFoundException;
import com.fag.musicalmodel.domain.instrumento.Instrumento;
import com.fag.musicalmodel.domain.usuario.Usuario;
import com.fag.musicalmodel.adapters.outbound.repository.JpaInstrumentoRepository;
import com.fag.musicalmodel.adapters.outbound.repository.JpaTipoUsuarioRepository;
import com.fag.musicalmodel.adapters.outbound.repository.JpaUsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

@Service
public class UsuarioService {

    private final JpaUsuarioRepository jpaUsuarioRepository;
    private final JpaInstrumentoRepository jpaInstrumentoRepository;
    private final JpaTipoUsuarioRepository jpaTipoUsuarioRepository;
    private final SimuladorService simuladorService;
    @Autowired
    private PasswordEncoder encoder;

    public UsuarioService(JpaUsuarioRepository jpaUsuarioRepository,
                          JpaInstrumentoRepository jpaInstrumentoRepository,
                          JpaTipoUsuarioRepository jpaTipoUsuarioRepository,
                          SimuladorService simuladorService) {
        this.jpaUsuarioRepository = jpaUsuarioRepository;
        this.jpaInstrumentoRepository = jpaInstrumentoRepository;
        this.jpaTipoUsuarioRepository = jpaTipoUsuarioRepository;
        this.simuladorService = simuladorService;
    }


    @Transactional
    public List<Usuario> findAll() {
        return jpaUsuarioRepository.findAll();
    }

    @Transactional
    public Usuario findById(Long id) {
        return buscarUsuario(id);
    }


    @Transactional
    public Usuario saveUsuario(UsuarioRequestDTO usuarioRequestDto) {
        Usuario usuario = new Usuario();
        usuario.setNome(usuarioRequestDto.nome());
        usuario.setEmail(normalizarEmail(usuarioRequestDto.email()));
        usuario.setSenha(encoder.encode(usuarioRequestDto.senha()));
        usuario.setCpf(usuarioRequestDto.cpf());
        usuario.setAtivo(true);
        usuario.setCep(usuarioRequestDto.cep());
        usuario.setEndereco(usuarioRequestDto.endereco());
        usuario.setNumero(usuarioRequestDto.numero());
        usuario.setTelefone(usuarioRequestDto.telefone());
        usuario.setAssinatura(false);
        usuario.setComplemento(usuarioRequestDto.complemento());
        usuario.setHorasEstudadas(0);

        if (usuarioRequestDto.idInstrumento() != null) {
            usuario.setInstrumento(buscarInstrumento(usuarioRequestDto.idInstrumento()));
        }
        usuario.setTipo_usuario(buscarTipoUsuario(UserRole.ALUNO.getCodigo()));

        Usuario usuarioSalvo = jpaUsuarioRepository.save(usuario);

        usuarioSalvo.setSimulador(simuladorService.criarSimulador(usuarioSalvo));
        return usuarioSalvo;
    }

    @Transactional
    public Usuario definirInstrumento(Long idUsuario, Long idInstrumento, JWTUserData solicitante) {
        boolean admin = solicitante.isAdmin();
        if (!admin && !idUsuario.equals(solicitante.userId())) {
            throw new BusinessException(HttpStatus.FORBIDDEN, "Você só pode definir o instrumento da sua própria conta");
        }
        Usuario usuario = buscarUsuario(idUsuario);
        if (usuario.getInstrumento() != null && !admin) {
            throw BusinessException.conflito("O instrumento já foi escolhido e não pode ser alterado");
        }
        usuario.setInstrumento(buscarInstrumento(idInstrumento));
        return jpaUsuarioRepository.save(usuario);
    }

    @CacheEvict(value = "matriculas", allEntries = true)
    @Transactional
    public Usuario updateUsuario(Long id, UsuarioRequestDTO usuarioRequestDto, JWTUserData solicitante) {
        Usuario usuarioUpdate = buscarUsuario(id);
        usuarioUpdate.setNome(usuarioRequestDto.nome());
        usuarioUpdate.setEmail(normalizarEmail(usuarioRequestDto.email()));
        usuarioUpdate.setSenha(encoder.encode(usuarioRequestDto.senha()));
        usuarioUpdate.setCpf(usuarioRequestDto.cpf());
        usuarioUpdate.setCep(usuarioRequestDto.cep());
        usuarioUpdate.setEndereco(usuarioRequestDto.endereco());
        usuarioUpdate.setNumero(usuarioRequestDto.numero());
        usuarioUpdate.setTelefone(usuarioRequestDto.telefone());
        usuarioUpdate.setComplemento(usuarioRequestDto.complemento());

        if (usuarioRequestDto.idInstrumento() != null) {
            usuarioUpdate.setInstrumento(buscarInstrumento(usuarioRequestDto.idInstrumento()));
        }
        if (usuarioRequestDto.idTipoUsuario() != null && solicitante.isAdmin()) {
            usuarioUpdate.setTipo_usuario(buscarTipoUsuario(usuarioRequestDto.idTipoUsuario()));
        }

        return jpaUsuarioRepository.save(usuarioUpdate);
    }

    @Transactional
    public Usuario updateAtivo(Long id, Boolean ativo) {
        Usuario usuario = buscarUsuario(id);
        usuario.setAtivo(ativo);
        return jpaUsuarioRepository.save(usuario);
    }

    @Transactional
    public Usuario updateAssinatura(Long id, Boolean assinatura) {
        Usuario usuario = buscarUsuario(id);
        usuario.setAssinatura(assinatura);
        return jpaUsuarioRepository.save(usuario);
    }

    @CacheEvict(value = "matriculas", allEntries = true)
    @Transactional
    public void deleteById(Long id) {
        if (!jpaUsuarioRepository.existsById(id)) {
            throw new ResourceNotFoundException("Usuário não encontrado: " + id);
        }
        jpaUsuarioRepository.deleteById(id);
        jpaUsuarioRepository.flush();
    }

    private Usuario buscarUsuario(Long id) {
        return jpaUsuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado: " + id));
    }

    private Instrumento buscarInstrumento(Long id) {
        return jpaInstrumentoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Instrumento não encontrado: " + id));
    }

    private UserRole buscarTipoUsuario(Long id) {
        boolean tipoValido = Arrays.stream(UserRole.values()).anyMatch(role -> role.getCodigo().equals(id));
        if (!tipoValido) {
            throw new ResourceNotFoundException("Tipo de usuário inexistente");
        }
        return jpaTipoUsuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tipo de usuário inexistente"));
    }

    private String normalizarEmail(String email) {
        return email == null ? null : email.trim().toLowerCase(Locale.ROOT);
    }
}
