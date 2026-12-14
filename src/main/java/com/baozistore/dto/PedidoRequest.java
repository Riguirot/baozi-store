package com.baozistore.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/** Dados aceitos no POST. O valorTotal é calculado pelo servidor. */
public record PedidoRequest(
        @NotNull(message = "O clienteId é obrigatório.")
        Long clienteId,

        @NotNull(message = "O produtoId é obrigatório.")
        Long produtoId,

        @NotNull(message = "A quantidade é obrigatória.")
        @Positive(message = "A quantidade deve ser maior que zero.")
        Integer quantidade) {
}
