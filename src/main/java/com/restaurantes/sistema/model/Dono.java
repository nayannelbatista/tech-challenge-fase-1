package com.restaurantes.sistema.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@Entity
@Table(name = "donos")
@EqualsAndHashCode(callSuper = true)
public class Dono extends Usuario {
    private String nomeRestaurante;
}
