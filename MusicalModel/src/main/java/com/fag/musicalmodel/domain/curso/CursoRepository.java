package com.fag.musicalmodel.domain.curso;

import java.util.List;
import java.util.Optional;

public interface CursoRepository {
    List<Curso> findAll();
    Optional<Curso> findById(Long id);
    Curso save(Curso curso);
    boolean existsById(Long id);
    void deleteById(Long id);
}
