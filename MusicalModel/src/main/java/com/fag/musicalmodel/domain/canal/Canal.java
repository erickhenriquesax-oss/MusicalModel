package com.fag.musicalmodel.domain.canal;


public class Canal {

    private Long idCanal;

    private String nome;

    private int agudo;

    private int medio;

    private int grave;

    private int volume;

    public Canal() {
    }

    public Canal(Long idCanal, String nome, int agudo, int medio, int grave, int volume) {
        this.idCanal = idCanal;
        this.nome = nome;
        this.agudo = agudo;
        this.medio = medio;
        this.grave = grave;
        this.volume = volume;
    }

    public Long getIdCanal() {
        return idCanal;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getAgudo() {
        return agudo;
    }

    public void setAgudo(int agudo) {
        this.agudo = agudo;
    }

    public int getMedio() {
        return medio;
    }

    public void setMedio(int medio) {
        this.medio = medio;
    }

    public int getGrave() {
        return grave;
    }

    public void setGrave(int grave) {
        this.grave = grave;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }
}