package com.fag.musicalmodel.application.service;

import com.fag.musicalmodel.domain.matricula.MatriculaRequestDTO;
import com.fag.musicalmodel.domain.matricula.MatriculaResponseDTO;
import com.fag.musicalmodel.domain.matricula.StatusMatricula;
import com.fag.musicalmodel.infrastructure.config.exception.BusinessException;
import com.fag.musicalmodel.infrastructure.config.exception.ResourceNotFoundException;
import com.fag.musicalmodel.domain.curso.CursoModel;
import com.fag.musicalmodel.domain.matricula.MatriculaModel;
import com.fag.musicalmodel.domain.usuario.UsuarioModel;
import com.fag.musicalmodel.adapters.outbound.repository.CursoRepository;
import com.fag.musicalmodel.adapters.outbound.repository.MatriculaRepository;
import com.fag.musicalmodel.adapters.outbound.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatriculaService {

    private final MatriculaRepository matriculaRepository;
    private final UsuarioRepository usuarioRepository;
    private final CursoRepository cursoRepository;

    public MatriculaService(MatriculaRepository matriculaRepository, UsuarioRepository usuarioRepository, CursoRepository cursoRepository) {
        this.matriculaRepository = matriculaRepository;
        this.usuarioRepository = usuarioRepository;
        this.cursoRepository = cursoRepository;
    }

    @Cacheable(value = "matriculas")
    @Transactional
    public List<MatriculaResponseDTO> getAllMatriculas(){
        return toDto(matriculaRepository.findAll());
    }


    @Transactional
    public List<MatriculaResponseDTO> getMatriculaByIdCurso(Long idCurso){
        return toDto(matriculaRepository.findByCursoModel_IdCurso(idCurso));
    }

    @Transactional
    public List<MatriculaResponseDTO> getMatriculaByIdUsuario(Long idUsuario){
        return toDto(matriculaRepository.findByUsuarioModel_IdUsuario(idUsuario));
    }

    @CacheEvict(value = "matriculas", allEntries = true)
    @Transactional
    public MatriculaResponseDTO saveMatricula(MatriculaRequestDTO matriculaRequestDto){
        UsuarioModel usuario = usuarioRepository.findById(matriculaRequestDto.idUsuario())
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado: " + matriculaRequestDto.idUsuario()));
        CursoModel curso = cursoRepository.findById(matriculaRequestDto.idCurso())
                .orElseThrow(() -> new ResourceNotFoundException("Curso não encontrado: " + matriculaRequestDto.idCurso()));

        if (!usuario.isAtivo()) {
            throw BusinessException.conflito("Usuário desativado não pode ser matriculado");
        }
        if (!curso.isAtivo()) {
            throw BusinessException.conflito("Não é possível se matricular em um curso inativo");
        }
        if (matriculaRepository.existsByUsuarioModel_IdUsuarioAndCursoModel_IdCursoAndStatus(
                usuario.getIdUsuario(), curso.getIdCurso(), StatusMatricula.ATIVA)) {
            throw BusinessException.conflito("O usuário já possui uma matrícula ativa neste curso");
        }

        MatriculaModel matricula = new MatriculaModel();
        matricula.setUsuarioModel(usuario);
        matricula.setCursoModel(curso);
        matricula.setStatus(StatusMatricula.ATIVA);

        return new MatriculaResponseDTO(matriculaRepository.save(matricula));
    }

    @CacheEvict(value = "matriculas", allEntries = true)
    @Transactional
    public MatriculaResponseDTO atualizarStatus(Long id, StatusMatricula novoStatus){
        MatriculaModel matricula = matriculaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Matrícula não encontrada: " + id));

        if (novoStatus == StatusMatricula.ATIVA && matriculaRepository
                .existsByUsuarioModel_IdUsuarioAndCursoModel_IdCursoAndStatusAndIdMatriculaNot(
                        matricula.getUsuarioModel().getIdUsuario(), matricula.getCursoModel().getIdCurso(),
                        StatusMatricula.ATIVA, id)) {
            throw BusinessException.conflito("O usuário já possui outra matrícula ativa neste curso");
        }

        matricula.setStatus(novoStatus);
        return new MatriculaResponseDTO(matriculaRepository.save(matricula));
    }

    @CacheEvict(value = "matriculas", allEntries = true)
    @Transactional
    public void deleteMatricula(Long id){
        if (!matriculaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Matrícula não encontrada: " + id);
        }
        matriculaRepository.deleteById(id);
    }

    private List<MatriculaResponseDTO> toDto(List<MatriculaModel> matriculas) {
        return matriculas.stream().map(MatriculaResponseDTO::new).toList();
    }
}
