package com.fag.musicalmodel.application.service;

import com.fag.musicalmodel.application.usecases.SimuladorUseCases;
import com.fag.musicalmodel.application.usecases.UsuarioUseCases;
import com.fag.musicalmodel.domain.instrumento.Instrumento;
import com.fag.musicalmodel.domain.instrumento.InstrumentoRepository;
import com.fag.musicalmodel.domain.tipoUsuario.UserRole;
import com.fag.musicalmodel.domain.usuario.Usuario;
import com.fag.musicalmodel.domain.usuario.UsuarioRepository;
import com.fag.musicalmodel.infrastructure.exception.BusinessException;
import com.fag.musicalmodel.infrastructure.exception.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

@Service
public class UsuarioService implements UsuarioUseCases {

    private final UsuarioRepository usuarioRepository;
    private final InstrumentoRepository instrumentoRepository;
    private final SimuladorUseCases simuladorUseCases;
    private final PasswordEncoder encoder;

    public UsuarioService(UsuarioRepository usuarioRepository,
                          InstrumentoRepository instrumentoRepository,
                          SimuladorUseCases simuladorUseCases,
                          PasswordEncoder encoder) {
        this.usuarioRepository = usuarioRepository;
        this.instrumentoRepository = instrumentoRepository;
        this.simuladorUseCases = simuladorUseCases;
        this.encoder = encoder;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Usuario> findAll() {
        return usuarioRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Usuario findById(Long id) {
        return buscarUsuario(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Usuario findByEmail(String email) {
        return usuarioRepository.findByEmail(normalizarEmail(email))
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado: " + email));
    }

    @Override
    @Transactional
    public Usuario saveUsuario(Usuario usuario) {
        usuario.setEmail(normalizarEmail(usuario.getEmail()));
        usuario.setSenha(encoder.encode(usuario.getSenha()));
        usuario.setAtivo(true);
        usuario.setAssinatura(false);
        usuario.setHorasEstudadas(0);
        usuario.setTipoUsuario(UserRole.ALUNO);
        if (usuario.getInstrumento() != null) {
            usuario.setInstrumento(buscarInstrumento(usuario.getInstrumento().getIdInstrumento()), false);
        }

        Usuario usuarioSalvo = usuarioRepository.saveUsuario(usuario);
        simuladorUseCases.criarSimulador(usuarioSalvo);
        return usuarioSalvo;
    }

    @Override
    @Transactional
    public Usuario definirInstrumento(Long idUsuario, Long idInstrumento, Long idSolicitante, boolean admin) {
        if (!admin && !idUsuario.equals(idSolicitante)) {
            throw new BusinessException(HttpStatus.FORBIDDEN, "Você só pode definir o instrumento da sua própria conta");
        }
        Usuario usuario = buscarUsuario(idUsuario);
        aplicarInstrumento(usuario, buscarInstrumento(idInstrumento), admin);
        return usuarioRepository.saveUsuario(usuario);
    }

    @Override
    @Transactional
    public Usuario updateUsuario(Long id, Usuario dados, Long idTipoUsuario, boolean admin) {
        Usuario usuario = buscarUsuario(id);
        usuario.setNome(dados.getNome());
        usuario.setEmail(normalizarEmail(dados.getEmail()));
        usuario.setSenha(encoder.encode(dados.getSenha()));
        usuario.setCpf(dados.getCpf());
        usuario.setCep(dados.getCep());
        usuario.setEndereco(dados.getEndereco());
        usuario.setNumero(dados.getNumero());
        usuario.setTelefone(dados.getTelefone());
        usuario.setComplemento(dados.getComplemento());

        if (dados.getInstrumento() != null) {
            aplicarInstrumento(usuario, buscarInstrumento(dados.getInstrumento().getIdInstrumento()), admin);
        }
        if (idTipoUsuario != null && admin) {
            usuario.setTipoUsuario(buscarTipoUsuario(idTipoUsuario));
        }

        return usuarioRepository.saveUsuario(usuario);
    }

    @Override
    @Transactional
    public Usuario updateAtivo(Long id, Boolean ativo) {
        Usuario usuario = buscarUsuario(id);
        usuario.setAtivo(ativo);
        return usuarioRepository.saveUsuario(usuario);
    }

    @Override
    @Transactional
    public Usuario updateAssinatura(Long id, Boolean assinatura) {
        Usuario usuario = buscarUsuario(id);
        usuario.setAssinatura(assinatura);
        return usuarioRepository.saveUsuario(usuario);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        buscarUsuario(id);
        usuarioRepository.deleteById(id);
    }

    private void aplicarInstrumento(Usuario usuario, Instrumento instrumento, boolean admin) {
        try {
            usuario.setInstrumento(instrumento, admin);
        } catch (IllegalStateException e) {
            throw BusinessException.conflito(e.getMessage());
        }
    }

    private Usuario buscarUsuario(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado: " + id));
    }

    private Instrumento buscarInstrumento(Long id) {
        return instrumentoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Instrumento não encontrado: " + id));
    }

    private UserRole buscarTipoUsuario(Long id) {
        return Arrays.stream(UserRole.values())
                .filter(role -> role.getCodigo().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Tipo de usuário inexistente"));
    }

    private String normalizarEmail(String email) {
        return email == null ? null : email.trim().toLowerCase(Locale.ROOT);
    }

    
}
