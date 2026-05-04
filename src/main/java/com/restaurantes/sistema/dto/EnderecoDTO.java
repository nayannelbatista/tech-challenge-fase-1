package com.restaurantes.sistema.dto;

import lombok.Data;

@Data
public class EnderecoDTO {
    private String rua;
    private String numero;
    private String cidade;
    private String cep;
}
