package com.restaurantes.sistema.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "usuarios")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Column(unique = true)
    private String email;

    private String login;
    private String senha;

    @Embedded
    private Endereco endereco;

    private LocalDateTime ultimaAlteracao;

    @PrePersist
    @PreUpdate
    public void atualizarData() {
        this.ultimaAlteracao = LocalDateTime.now();
    }
}
