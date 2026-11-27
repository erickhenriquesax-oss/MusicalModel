package com.fag.musicalmodel.adapters.outbound.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tb_simulador")
@Getter
@Setter
public class JpaSimuladorEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSimulador;

    @OneToOne
    @JoinColumn(name = "id_usuario", unique = true, nullable = false)
    private JpaUsuarioEntity usuario;

    @Column(name = "volume_master")
    private Integer volume_master;

    @OneToMany(mappedBy = "simulador", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("idCanal ASC")
    private List<JpaCanalEntity> canal = new ArrayList<>();
}
