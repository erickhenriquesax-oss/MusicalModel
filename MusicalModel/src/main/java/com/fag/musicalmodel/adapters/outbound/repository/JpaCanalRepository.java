package com.fag.musicalmodel.adapters.outbound.repository;

import com.fag.musicalmodel.adapters.outbound.entities.JpaCanalEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JpaCanalRepository extends JpaRepository<JpaCanalEntity, Long> {

    List<JpaCanalEntity> findBySimulador_IdSimuladorOrderByIdCanalAsc(Long id);

}
