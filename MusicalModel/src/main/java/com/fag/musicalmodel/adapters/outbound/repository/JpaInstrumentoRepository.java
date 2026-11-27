package com.fag.musicalmodel.adapters.outbound.repository;

import com.fag.musicalmodel.adapters.outbound.entities.JpaInstrumentoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaInstrumentoRepository extends JpaRepository<JpaInstrumentoEntity, Long> {

    JpaInstrumentoEntity findInstrumentoByIdInstrumento(Long id);

    JpaInstrumentoEntity findInstrumentoByNome(String nome);
}
