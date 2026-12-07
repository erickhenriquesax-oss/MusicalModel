package com.fag.musicalmodel.application.usecases;

import com.fag.musicalmodel.domain.instrumento.Instrumento;

import java.util.List;

public interface InstrumentoUseCases {

    List<Instrumento> findAll();
    Instrumento saveInstrumento(Instrumento instrumento);
    Instrumento findById(Long id);
    void deleteInstrumento(Long id);

}
