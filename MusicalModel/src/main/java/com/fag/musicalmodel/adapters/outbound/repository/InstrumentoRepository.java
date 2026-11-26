package com.fag.musicalmodel.adapters.outbound.repository;

import com.fag.musicalmodel.domain.instrumento.InstrumentoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstrumentoRepository extends JpaRepository<InstrumentoModel, Long> {

    InstrumentoModel findInstrumentoModelByIdInstrumento(Long id);

    InstrumentoModel findInstrumentoModelByNome(String nome);
}
