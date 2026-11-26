package com.fag.musicalmodel.domain.usuario;


import com.fag.musicalmodel.domain.instrumento.InstrumentoModel;
import com.fag.musicalmodel.domain.matricula.MatriculaModel;
import com.fag.musicalmodel.domain.simulador.SimuladorModel;
import com.fag.musicalmodel.domain.tipoUsuario.TipoUsuarioModel;
import com.fag.musicalmodel.domain.tipoUsuario.UserRole;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.io.Serializable;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "tb_usuario")
@Getter @Setter
public class UsuarioModel implements Serializable, UserDetails {
    private static final long serialVersionUID = 1L;

    @Setter(AccessLevel.NONE)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idUsuario;

    @Column(length = 70, nullable = false)
    private String nome;

    @Column(length = 100, nullable = false,  unique = true)
    private String email;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(length = 100, nullable = false)
    private String senha;

    @Column(length = 14, nullable = false, unique = true)
    private String cpf;

    @Column(nullable = false)
    private boolean ativo;

    @Column(length = 11)
    private String cep;

    @Column(length = 100)
    private String endereco;

    @Column(length = 6)
    private Long numero;

    @Column(length = 50)
    private String complemento;

    @Column(length = 13)
    private String telefone;

    @Column()
    private boolean assinatura;

    @Column(length = 5)
    private int horas_estudadas;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_usuario")
    private TipoUsuarioModel tipo_usuario;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_instrumento")
    private InstrumentoModel instrumentoModel;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @OneToMany(mappedBy = "usuarioModel", fetch = FetchType.LAZY)
    private Set<MatriculaModel> matriculaModel = new HashSet<>();

    @OneToOne(mappedBy = "usuarioModel", cascade = CascadeType.ALL)
    private SimuladorModel simuladorModel;

    @JsonIgnore
    public UserRole getUserRole() {
        return this.tipo_usuario != null ? this.tipo_usuario.toUserRole() : null;
    }


    @JsonIgnore
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (getUserRole() != null && getUserRole().getAuthority() != null) {
            return List.of(new SimpleGrantedAuthority(getUserRole().getAuthority()));
        }
        return List.of();
    }

    @JsonIgnore
    @Override
    public @Nullable String getPassword() {
        return this.senha;
    }

    @JsonIgnore
    @Override
    public String getUsername() {
        return this.email;
    }

    @JsonIgnore
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @JsonIgnore
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @JsonIgnore
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @JsonIgnore
    @Override
    public boolean isEnabled() {
        return true;
    }
}
