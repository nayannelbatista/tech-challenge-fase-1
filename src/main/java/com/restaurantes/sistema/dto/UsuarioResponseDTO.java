package com.restaurantes.sistema.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UsuarioResponseDTO {
    private Long id;
    private String nome;
    private String email;
    private String login;
    private String tipo;
    private EnderecoDTO endereco;
    private LocalDateTime ultimaAlteracao;
}
