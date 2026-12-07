package com.fag.musicalmodel.adapters.outbound.repository.implementation;

import com.fag.musicalmodel.adapters.outbound.entities.JpaCanalEntity;
import com.fag.musicalmodel.adapters.outbound.entities.JpaSimuladorEntity;
import com.fag.musicalmodel.adapters.outbound.repository.JpaCanalRepository;
import com.fag.musicalmodel.domain.canal.Canal;
import com.fag.musicalmodel.domain.canal.CanalRepository;
import com.fag.musicalmodel.util.mappers.CanalMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class CanalRepositoryImpl implements CanalRepository {

    @Autowired
    private JpaCanalRepository jpaCanalRepository;

    @Override
    public Optional<Canal> findById(Long id) {
        return jpaCanalRepository.findById(id).map(CanalMapper::toDomain);
    }

    @Override
    public List<Canal> findBySimuladorId(Long idSimulador) {
        return jpaCanalRepository.findBySimulador_IdSimuladorOrderByIdCanalAsc(idSimulador).stream()
                .map(CanalMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Long> findIdUsuarioDono(Long idCanal) {
        return jpaCanalRepository.findById(idCanal)
                .map(canal -> canal.getSimulador().getUsuario().getIdUsuario());
    }

    @Override
    public Canal save(Canal canal) {
        JpaSimuladorEntity simulador = jpaCanalRepository.findById(canal.getIdCanal())
                .map(JpaCanalEntity::getSimulador)
                .orElseThrow();
        JpaCanalEntity canalEntity = CanalMapper.toEntity(canal, simulador);
        return CanalMapper.toDomain(jpaCanalRepository.save(canalEntity));
    }
}
