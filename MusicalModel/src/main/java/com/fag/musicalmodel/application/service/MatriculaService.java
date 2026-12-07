package com.fag.musicalmodel.application.service;

import com.fag.musicalmodel.application.usecases.MatriculaUseCases;
import com.fag.musicalmodel.domain.curso.Curso;
import com.fag.musicalmodel.domain.curso.CursoRepository;
import com.fag.musicalmodel.domain.matricula.Matricula;
import com.fag.musicalmodel.domain.matricula.MatriculaRepository;
import com.fag.musicalmodel.domain.matricula.StatusMatricula;
import com.fag.musicalmodel.domain.usuario.Usuario;
import com.fag.musicalmodel.domain.usuario.UsuarioRepository;
import com.fag.musicalmodel.infrastructure.exception.BusinessException;
import com.fag.musicalmodel.infrastructure.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MatriculaService implements MatriculaUseCases {

    private final MatriculaRepository matriculaRepository;
    private final UsuarioRepository usuarioRepository;
    private final CursoRepository cursoRepository;

    public MatriculaService(MatriculaRepository matriculaRepository,
                            UsuarioRepository usuarioRepository,
                            CursoRepository cursoRepository) {
        this.matriculaRepository = matriculaRepository;
        this.usuarioRepository = usuarioRepository;
        this.cursoRepository = cursoRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Matricula> findAll() {
        return matriculaRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Matricula> findByCursoId(Long idCurso) {
        return matriculaRepository.findByCursoId(idCurso);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Matricula> findByUsuarioId(Long idUsuario, Long idSolicitante, boolean admin) {
        Permissao.exigirDono(idUsuario, idSolicitante, admin, "Você só pode consultar as suas próprias matrículas");
        return matriculaRepository.findByUsuarioId(idUsuario);
    }

    @Override
    @Transactional
    public Matricula saveMatricula(Long idUsuario, Long idCurso, Long idSolicitante, boolean admin) {
        Permissao.exigirDono(idUsuario, idSolicitante, admin, "Você só pode criar matrículas para a sua própria conta");
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado: " + idUsuario));
        Curso curso = cursoRepository.findById(idCurso)
                .orElseThrow(() -> new ResourceNotFoundException("Curso não encontrado: " + idCurso));

        if (!usuario.isAtivo()) {
            throw BusinessException.conflito("Usuário desativado não pode ser matriculado");
        }
        if (!curso.isAtivo()) {
            throw BusinessException.conflito("Não é possível se matricular em um curso inativo");
        }
        if (matriculaRepository.existsAtiva(idUsuario, idCurso)) {
            throw BusinessException.conflito("O usuário já possui uma matrícula ativa neste curso");
        }

        return matriculaRepository.save(new Matricula(null, usuario, curso, StatusMatricula.ATIVA));
    }

    @Override
    @Transactional
    public Matricula atualizarStatus(Long id, StatusMatricula novoStatus, Long idSolicitante, boolean admin) {
        Matricula matricula = matriculaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Matrícula não encontrada: " + id));
        Permissao.exigirDono(matricula.getUsuario().getIdUsuario(), idSolicitante, admin,
                "Você só pode alterar as suas próprias matrículas");

        if (novoStatus == StatusMatricula.ATIVA && matricula.getStatus() != StatusMatricula.ATIVA) {
            if (!matricula.getUsuario().isAtivo()) {
                throw BusinessException.conflito("Usuário desativado não pode ter matrícula reativada");
            }
            if (!matricula.getCurso().isAtivo()) {
                throw BusinessException.conflito("Não é possível reativar matrícula em um curso inativo");
            }
            if (matriculaRepository.existsOutraAtiva(
                    matricula.getUsuario().getIdUsuario(), matricula.getCurso().getIdCurso(), id)) {
                throw BusinessException.conflito("O usuário já possui outra matrícula ativa neste curso");
            }
        }

        matricula.setStatus(novoStatus);
        return matriculaRepository.save(matricula);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (!matriculaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Matrícula não encontrada: " + id);
        }
        matriculaRepository.deleteById(id);
    }
}
