package com.fag.musicalmodel.adapters.outbound.repository.implementation;

import com.fag.musicalmodel.adapters.outbound.entities.JpaInstrumentoEntity;
import com.fag.musicalmodel.adapters.outbound.repository.JpaInstrumentoRepository;
import com.fag.musicalmodel.domain.instrumento.Instrumento;
import com.fag.musicalmodel.domain.instrumento.InstrumentoRepository;
import com.fag.musicalmodel.util.mappers.InstrumentoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class InstrumentoRepositoryImpl implements InstrumentoRepository {

    @Autowired
    private JpaInstrumentoRepository jpaInstrumentoRepository;

    @Override
    public Optional<Instrumento> findById(Long id) {
        return jpaInstrumentoRepository.findById(id).map(InstrumentoMapper::toDomain);
    }

    @Override
    public List<Instrumento> findAll() {
        return jpaInstrumentoRepository.findAll().stream().map(InstrumentoMapper::toDomain).toList();
    }

    @Override
    public Instrumento save(Instrumento instrumento) {
        JpaInstrumentoEntity instrumentoEntity = InstrumentoMapper.toEntity(instrumento);
        return InstrumentoMapper.toDomain(jpaInstrumentoRepository.save(instrumentoEntity));
    }

    @Override
    public void deleteById(Long id) {
        jpaInstrumentoRepository.deleteById(id);
        jpaInstrumentoRepository.flush();
    }

}
