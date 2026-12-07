package com.fag.musicalmodel.adapters.outbound.repository.implementation;

import com.fag.musicalmodel.adapters.outbound.entities.JpaSimuladorEntity;
import com.fag.musicalmodel.adapters.outbound.repository.JpaSimuladorRepository;
import com.fag.musicalmodel.domain.simulador.Simulador;
import com.fag.musicalmodel.domain.simulador.SimuladorRepository;
import com.fag.musicalmodel.util.mappers.SimuladorMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class SimuladorRepositoryImpl implements SimuladorRepository {

    @Autowired
    private JpaSimuladorRepository simuladorRepository;

    @Override
    public Simulador save(Simulador simulador) {
        JpaSimuladorEntity simuladorEntity = SimuladorMapper.toEntity(simulador);
        return SimuladorMapper.toDomain(simuladorRepository.save(simuladorEntity));
    }

    @Override
    public Optional<Simulador> findById(Long id) {
        return simuladorRepository.findById(id).map(SimuladorMapper::toDomain);
    }

    @Override
    public Optional<Simulador> findByUsuarioId(Long idUsuario) {
        return simuladorRepository.findByUsuario_IdUsuario(idUsuario).map(SimuladorMapper::toDomain);
    }

    @Override
    public List<Simulador> findAll() {
        return simuladorRepository.findAll().stream().map(SimuladorMapper::toDomain).toList();
    }

    @Override
    public void delete(Long id) {
        simuladorRepository.deleteById(id);
        simuladorRepository.flush();
    }
}
