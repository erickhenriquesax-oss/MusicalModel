package com.fag.musicalmodel.application.service;

import com.fag.musicalmodel.adapters.outbound.entities.JpaCursoEntity;
import com.fag.musicalmodel.adapters.outbound.entities.JpaMatriculaEntity;
import com.fag.musicalmodel.adapters.outbound.entities.JpaUsuarioEntity;
import com.fag.musicalmodel.domain.matricula.MatriculaRequestDTO;
import com.fag.musicalmodel.domain.matricula.MatriculaResponseDTO;
import com.fag.musicalmodel.domain.matricula.StatusMatricula;
import com.fag.musicalmodel.infrastructure.exception.BusinessException;
import com.fag.musicalmodel.infrastructure.exception.ResourceNotFoundException;
import com.fag.musicalmodel.domain.curso.Curso;
import com.fag.musicalmodel.domain.matricula.Matricula;
import com.fag.musicalmodel.domain.usuario.Usuario;
import com.fag.musicalmodel.adapters.outbound.repository.JpaCursoRepository;
import com.fag.musicalmodel.adapters.outbound.repository.JpaMatriculaRepository;
import com.fag.musicalmodel.adapters.outbound.repository.JpaUsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatriculaService {

    private final JpaMatriculaRepository jpaMatriculaRepository;
    private final JpaUsuarioRepository jpaUsuarioRepository;
    private final JpaCursoRepository jpaCursoRepository;

    public MatriculaService(JpaMatriculaRepository jpaMatriculaRepository, JpaUsuarioRepository jpaUsuarioRepository, JpaCursoRepository jpaCursoRepository) {
        this.jpaMatriculaRepository = jpaMatriculaRepository;
        this.jpaUsuarioRepository = jpaUsuarioRepository;
        this.jpaCursoRepository = jpaCursoRepository;
    }

    @Cacheable(value = "matriculas")
    @Transactional
    public List<MatriculaResponseDTO> getAllMatriculas(){
        return toDto(jpaMatriculaRepository.findAll());
    }


    @Transactional
    public List<MatriculaResponseDTO> getMatriculaByIdCurso(Long idCurso){
        return toDto(jpaMatriculaRepository.findByCurso_IdCurso(idCurso));
    }

    @Transactional
    public List<MatriculaResponseDTO> getMatriculaByIdUsuario(Long idUsuario){
        return toDto(jpaMatriculaRepository.findByUsuario_IdUsuario(idUsuario));
    }

    @CacheEvict(value = "matriculas", allEntries = true)
    @Transactional
    public MatriculaResponseDTO saveMatricula(MatriculaRequestDTO matriculaRequestDto){
        JpaUsuarioEntity usuario = jpaUsuarioRepository.findById(matriculaRequestDto.idUsuario())
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado: " + matriculaRequestDto.idUsuario()));
        JpaCursoEntity curso = jpaCursoRepository.findById(matriculaRequestDto.idCurso())
                .orElseThrow(() -> new ResourceNotFoundException("Curso não encontrado: " + matriculaRequestDto.idCurso()));

        if (!usuario.isAtivo()) {
            throw BusinessException.conflito("Usuário desativado não pode ser matriculado");
        }
        if (!curso.isAtivo()) {
            throw BusinessException.conflito("Não é possível se matricular em um curso inativo");
        }
        if (jpaMatriculaRepository.existsByUsuario_IdUsuarioAndCurso_IdCursoAndStatus(
                usuario.getIdUsuario(), curso.getIdCurso(), StatusMatricula.ATIVA)) {
            throw BusinessException.conflito("O usuário já possui uma matrícula ativa neste curso");
        }

        JpaMatriculaEntity matricula = new JpaMatriculaEntity();
        matricula.setUsuario(usuario);
        matricula.setCurso(curso);
        matricula.setStatus(StatusMatricula.ATIVA);

        return new MatriculaResponseDTO(jpaMatriculaRepository.save(matricula));
    }

    @CacheEvict(value = "matriculas", allEntries = true)
    @Transactional
    public MatriculaResponseDTO atualizarStatus(Long id, StatusMatricula novoStatus){
        Matricula matricula = jpaMatriculaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Matrícula não encontrada: " + id));

        if (novoStatus == StatusMatricula.ATIVA && jpaMatriculaRepository
                .existsByUsuario_IdUsuarioAndCurso_IdCursoAndStatusAndIdMatriculaNot(
                        matricula.getUsuario().getIdUsuario(), matricula.getCurso().getIdCurso(),
                        StatusMatricula.ATIVA, id)) {
            throw BusinessException.conflito("O usuário já possui outra matrícula ativa neste curso");
        }

        matricula.setStatus(novoStatus);
        return new MatriculaResponseDTO(jpaMatriculaRepository.save(matricula));
    }

    @CacheEvict(value = "matriculas", allEntries = true)
    @Transactional
    public void deleteMatricula(Long id){
        if (!jpaMatriculaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Matrícula não encontrada: " + id);
        }
        jpaMatriculaRepository.deleteById(id);
    }

    private List<MatriculaResponseDTO> toDto(List<Matricula> matriculas) {
        return matriculas.stream().map(MatriculaResponseDTO::new).toList();
    }
}
