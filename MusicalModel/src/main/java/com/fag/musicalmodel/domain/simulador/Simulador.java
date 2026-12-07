package com.fag.musicalmodel.domain.simulador;

import com.fag.musicalmodel.domain.canal.Canal;
import com.fag.musicalmodel.domain.usuario.Usuario;

import java.util.ArrayList;
import java.util.List;

public class Simulador {

    public static final int VOLUME_MASTER_PADRAO = 80;
    public static final int QUANTIDADE_CANAIS = 8;
    public static final int VALOR_PADRAO_CANAL = 50;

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

    public static Simulador criarPadrao(Usuario usuario) {
        Simulador simulador = new Simulador(null, usuario, VOLUME_MASTER_PADRAO);
        for (int i = 1; i <= QUANTIDADE_CANAIS; i++) {
            simulador.canais.add(new Canal(null, "Canal " + i, VALOR_PADRAO_CANAL,
                    VALOR_PADRAO_CANAL, VALOR_PADRAO_CANAL, VALOR_PADRAO_CANAL));
        }
        return simulador;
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

    public void setCanais(List<Canal> canais) {
        this.canais = canais;
    }
}
