package com.fag.musicalmodel.domain.instrumento;

import java.util.List;
import java.util.Optional;

public interface InstrumentoRepository {
    Optional<Instrumento> findById(Long id);
    List<Instrumento> findAll();
    Instrumento save(Instrumento instrumento);
    void deleteById(Long id);

}
