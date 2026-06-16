package com.infnet.dtos;

import com.infnet.model.ItemPedido;
import com.infnet.model.Pedido;

import java.util.List;

public record PedidoRequestDTO(
        List<ItemPedido> produtos
) {
    public static Pedido toDomain(PedidoRequestDTO dto){
        return new Pedido(dto.produtos());
    }
}
