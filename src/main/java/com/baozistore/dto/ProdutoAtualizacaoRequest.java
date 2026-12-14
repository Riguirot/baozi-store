package com.baozistore.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** Dados do PUT: substituição integral, todos os campos são obrigatórios. */
public record ProdutoAtualizacaoRequest(
        @NotBlank(message = "O nome é obrigatório.")
        @Size(max = 255, message = "O nome deve ter no máximo 255 caracteres.")
        String nome,

        @NotNull(message = "O preço é obrigatório.")
        @DecimalMin(value = "0.01", message = "O preço deve ser maior que zero.")
        @Digits(integer = 8, fraction = 2, message = "O preço aceita até 8 dígitos inteiros e 2 casas decimais.")
        BigDecimal preco,

        @NotNull(message = "O campo estoque é obrigatório.")
        Boolean estoque) {
}
