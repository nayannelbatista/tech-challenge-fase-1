package com.restaurantes.sistema.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SenhaDTO {
    @NotBlank(message = "Senha atual é obrigatória")
    private String senhaAtual;

    @NotBlank(message = "Nova senha é obrigatória")
    private String novaSenha;
}
