package com.fag.musicalmodel.domain.matricula;

import java.util.List;
import java.util.Optional;

public interface MatriculaRepository {
    List<Matricula> findAll();
    List<Matricula> findByCursoId(Long idCurso);
    List<Matricula> findByUsuarioId(Long idUsuario);
    Optional<Matricula> findById(Long id);
    Matricula save(Matricula matricula);
    boolean existsById(Long id);
    void deleteById(Long id);
    boolean existsAtiva(Long idUsuario, Long idCurso);
    boolean existsOutraAtiva(Long idUsuario, Long idCurso, Long idMatricula);
}
