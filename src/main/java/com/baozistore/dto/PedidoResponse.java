package com.baozistore.dto;

import java.math.BigDecimal;

import com.baozistore.model.Pedido;

public record PedidoResponse(Long id, Long clienteId, Long produtoId, Integer quantidade, BigDecimal valorTotal) {

    public static PedidoResponse de(Pedido pedido) {
        return new PedidoResponse(pedido.getId(), pedido.getCliente().getId(), pedido.getProduto().getId(),
                pedido.getQuantidade(), pedido.getValorTotal());
    }
}
