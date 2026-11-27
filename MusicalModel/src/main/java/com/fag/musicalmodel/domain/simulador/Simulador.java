package com.fag.musicalmodel.domain.simulador;

import com.fag.musicalmodel.domain.canal.Canal;
import com.fag.musicalmodel.domain.usuario.Usuario;

import java.util.ArrayList;
import java.util.List;

public class Simulador {


    private Long idSimulador;

    private Usuario usuario;

    private Integer volumeMaster;

    private List<Canal> canais = new ArrayList<Canal>();

    public Simulador() {
    }

    public Simulador(Long idSimulador, Usuario usuario, Integer volumeMaster) {
        this.idSimulador = idSimulador;
        this.usuario = usuario;
        this.volumeMaster = volumeMaster;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Integer getVolumeMaster() {
        return volumeMaster;
    }

    public void setVolumeMaster(Integer volume_master) {
        this.volumeMaster = volume_master;
    }

    public Long getIdSimulador() {
        return idSimulador;
    }

    public List<Canal> getCanais() {
        return canais;
    }

    public void setCana1s(List<Canal> canais) {
        this.canais = canais;
    }
}
