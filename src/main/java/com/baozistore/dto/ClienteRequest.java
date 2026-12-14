package com.baozistore.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Dados aceitos no POST. O id e o clienteDesde são definidos pelo servidor. */
public record ClienteRequest(
        @NotBlank(message = "O nome é obrigatório.")
        @Size(max = 255, message = "O nome deve ter no máximo 255 caracteres.")
        String nome) {
}
