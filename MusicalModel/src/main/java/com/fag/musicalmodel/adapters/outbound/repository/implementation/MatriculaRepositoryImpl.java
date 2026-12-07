package com.fag.musicalmodel.adapters.outbound.repository.implementation;

import com.fag.musicalmodel.adapters.outbound.entities.JpaMatriculaEntity;
import com.fag.musicalmodel.adapters.outbound.repository.JpaMatriculaRepository;
import com.fag.musicalmodel.domain.matricula.Matricula;
import com.fag.musicalmodel.domain.matricula.MatriculaRepository;
import com.fag.musicalmodel.domain.matricula.StatusMatricula;
import com.fag.musicalmodel.util.mappers.MatriculaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class MatriculaRepositoryImpl implements MatriculaRepository {

    @Autowired
    private JpaMatriculaRepository jpaMatriculaRepository;

    @Override
    public List<Matricula> findAll() {
        return toDomain(jpaMatriculaRepository.findAll());
    }

    @Override
    public List<Matricula> findByCursoId(Long idCurso) {
        return toDomain(jpaMatriculaRepository.findByCurso_IdCurso(idCurso));
    }

    @Override
    public List<Matricula> findByUsuarioId(Long idUsuario) {
        return toDomain(jpaMatriculaRepository.findByUsuario_IdUsuario(idUsuario));
    }

    @Override
    public Optional<Matricula> findById(Long id) {
        return jpaMatriculaRepository.findById(id).map(MatriculaMapper::toDomain);
    }

    @Override
    public Matricula save(Matricula matricula) {
        JpaMatriculaEntity matriculaEntity = MatriculaMapper.toEntity(matricula);
        return MatriculaMapper.toDomain(jpaMatriculaRepository.save(matriculaEntity));
    }

    @Override
    public boolean existsById(Long id) {
        return jpaMatriculaRepository.existsById(id);
    }

    @Override
    public void deleteById(Long id) {
        jpaMatriculaRepository.deleteById(id);
        jpaMatriculaRepository.flush();
    }

    @Override
    public boolean existsAtiva(Long idUsuario, Long idCurso) {
        return jpaMatriculaRepository.existsByUsuario_IdUsuarioAndCurso_IdCursoAndStatus(
                idUsuario, idCurso, StatusMatricula.ATIVA);
    }

    @Override
    public boolean existsOutraAtiva(Long idUsuario, Long idCurso, Long idMatricula) {
        return jpaMatriculaRepository.existsByUsuario_IdUsuarioAndCurso_IdCursoAndStatusAndIdMatriculaNot(
                idUsuario, idCurso, StatusMatricula.ATIVA, idMatricula);
    }

    private List<Matricula> toDomain(List<JpaMatriculaEntity> entities) {
        return entities.stream().map(MatriculaMapper::toDomain).toList();
    }
}
