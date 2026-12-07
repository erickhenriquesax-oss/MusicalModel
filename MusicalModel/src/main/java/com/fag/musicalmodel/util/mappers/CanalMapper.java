package com.fag.musicalmodel.util.mappers;

import com.fag.musicalmodel.adapters.outbound.entities.JpaCanalEntity;
import com.fag.musicalmodel.adapters.outbound.entities.JpaSimuladorEntity;
import com.fag.musicalmodel.domain.canal.Canal;
import com.fag.musicalmodel.adapters.inbound.dto.canal.CanalRequestDTO;
import com.fag.musicalmodel.adapters.inbound.dto.canal.CanalResponseDTO;

public final class CanalMapper {

    private CanalMapper() {
    }

    public static Canal toDomain(CanalRequestDTO request) {
        return new Canal(null, null, request.agudo(), request.medio(), request.grave(), request.volume());
    }

    public static Canal toDomain(JpaCanalEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Canal(
                entity.getIdCanal(),
                entity.getNome(),
                entity.getAgudo(),
                entity.getMedio(),
                entity.getGrave(),
                entity.getVolume()
        );
    }

    public static JpaCanalEntity toEntity(Canal canal, JpaSimuladorEntity simulador) {
        if (canal == null) {
            return null;
        }
        JpaCanalEntity entity = new JpaCanalEntity();
        entity.setIdCanal(canal.getIdCanal());
        entity.setNome(canal.getNome());
        entity.setAgudo(canal.getAgudo());
        entity.setMedio(canal.getMedio());
        entity.setGrave(canal.getGrave());
        entity.setVolume(canal.getVolume());
        entity.setSimulador(simulador);
        return entity;
    }

    public static CanalResponseDTO toResponse(Canal canal) {
        return new CanalResponseDTO(
                canal.getIdCanal(),
                canal.getNome(),
                canal.getAgudo(),
                canal.getMedio(),
                canal.getGrave(),
                canal.getVolume()
        );
    }
}
