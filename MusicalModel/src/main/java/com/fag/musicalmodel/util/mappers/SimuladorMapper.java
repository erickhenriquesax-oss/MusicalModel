package com.fag.musicalmodel.util.mappers;

import com.fag.musicalmodel.adapters.outbound.entities.JpaSimuladorEntity;
import com.fag.musicalmodel.domain.simulador.Simulador;
import com.fag.musicalmodel.adapters.inbound.dto.simulador.SimuladorResponseDTO;

public final class SimuladorMapper {

    private SimuladorMapper() {
    }

    public static Simulador toDomain(JpaSimuladorEntity entity) {
        if (entity == null) {
            return null;
        }
        Simulador simulador = new Simulador(
                entity.getIdSimulador(),
                UsuarioMapper.toDomain(entity.getUsuario()),
                entity.getVolume_master()
        );
        entity.getCanal().stream()
                .map(CanalMapper::toDomain)
                .forEach(simulador.getCanais()::add);
        return simulador;
    }

    public static JpaSimuladorEntity toEntity(Simulador simulador) {
        if (simulador == null) {
            return null;
        }
        JpaSimuladorEntity entity = new JpaSimuladorEntity();
        entity.setIdSimulador(simulador.getIdSimulador());
        entity.setUsuario(UsuarioMapper.toEntity(simulador.getUsuario()));
        entity.setVolume_master(simulador.getVolumeMaster());
        simulador.getCanais().stream()
                .map(canal -> CanalMapper.toEntity(canal, entity))
                .forEach(entity.getCanal()::add);
        return entity;
    }

    public static SimuladorResponseDTO toResponse(Simulador simulador) {
        return new SimuladorResponseDTO(
                simulador.getIdSimulador(),
                simulador.getVolumeMaster(),
                simulador.getCanais().stream().map(CanalMapper::toResponse).toList()
        );
    }
}
