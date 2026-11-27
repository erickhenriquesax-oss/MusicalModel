package com.fag.musicalmodel.domain.usuario;


import com.fag.musicalmodel.domain.instrumento.Instrumento;
import com.fag.musicalmodel.domain.tipoUsuario.UserRole;


public class Usuario {

    private Long idUsuario;

    private String nome;

    private String email;

    private String senha;

    private String cpf;

    private boolean ativo;

    private String cep;

    private String endereco;

    private Long numero;

    private String complemento;

    private String telefone;

    private boolean assinatura;

    private int horasEstudadas;

    private UserRole tipoUsuario;

    private Instrumento instrumento;


    public Usuario() {}

    public Usuario(Long idUsuario, String nome, String email, String cpf, String senha,
                   boolean ativo, String cep, String endereco, Long numero, String complemento,
                   String telefone, boolean assinatura, int horasEstudadas, UserRole tipoUsuario,
                   Instrumento instrumento) {
        this.idUsuario = idUsuario;
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.senha = senha;
        this.ativo = ativo;
        this.cep = cep;
        this.endereco = endereco;
        this.numero = numero;
        this.complemento = complemento;
        this.telefone = telefone;
        this.assinatura = assinatura;
        this.horasEstudadas = horasEstudadas;
        this.tipoUsuario = tipoUsuario;
        this.instrumento = instrumento;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public Long getNumero() {
        return numero;
    }

    public void setNumero(Long numero) {
        this.numero = numero;
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public boolean isAssinatura() {
        return assinatura;
    }

    public void setAssinatura(boolean assinatura) {
        this.assinatura = assinatura;
    }

    public int getHorasEstudadas() {
        return horasEstudadas;
    }

    public void setHorasEstudadas(int horas_estudadas) {
        this.horasEstudadas = horas_estudadas;
    }

    public UserRole getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipo_usuario(UserRole tipo_usuario) {
        this.tipoUsuario = tipo_usuario;
    }

    public Instrumento getInstrumento() {
        return instrumento;
    }

    public void setInstrumento(Instrumento instrumento, boolean admin) {
        if (this.instrumento != null && !admin) {
            throw new IllegalStateException("O instrumento já foi escolhido e não pode ser alterado");
        }
        this.instrumento = instrumento;
    }

}
