package com.fag.musicalmodel.domain.canal;


import com.fag.musicalmodel.domain.simulador.SimuladorModel;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "tb_canal")
@Getter @Setter
public class CanalModel implements Serializable {
    private static final long serialVersionUID = 1L;


    @Setter(AccessLevel.NONE)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCanal;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne
    @JoinColumn(name = "id_simulador",  nullable = false)
    private SimuladorModel simuladorModel;

    @Column(name = "nome", length = 30)
    private String nome;

    @Column(name = "agudo")
    private int agudo;

    @Column(name = "medio")
    private int medio;

    @Column(name = "grave")
    private int grave;

    @Column
    private int volume;
}