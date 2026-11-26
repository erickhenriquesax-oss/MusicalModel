package com.fag.musicalmodel.adapters.outbound.repository;

import com.fag.musicalmodel.domain.curso.CursoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<CursoModel, Long> {
}
