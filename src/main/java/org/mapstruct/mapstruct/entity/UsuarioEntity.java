package org.mapstruct.mapstruct.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import org.mapstruct.mapstruct.entity.Endereco;
import org.mapstruct.mapstruct.entity.PedidoEntity;

import java.time.LocalDateTime;
import java.util.List;

@Entity
public class UsuarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String nomeCliente;
    @Column(unique = true)
    @Email
    private String email;
    private String senha;
    private LocalDateTime dataCriacao;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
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

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public List<PedidoEntity> getPedidoEntityList() {
        return pedidoEntityList;
    }

    public void setPedidoEntityList(List<PedidoEntity> pedidoEntityList) {
        this.pedidoEntityList = pedidoEntityList;
    }

    @Embedded
    private Endereco endereco;

    @OneToMany(mappedBy = "usuarioEntity")
    private List<PedidoEntity> pedidoEntityList;

    // getters/setters
}