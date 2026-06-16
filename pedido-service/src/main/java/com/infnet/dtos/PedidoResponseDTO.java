package com.infnet.dtos;

import com.infnet.model.ItemPedido;
import com.infnet.model.Pedido;
import com.infnet.model.enums.StatusPedido;
import java.time.LocalDateTime;
import java.util.List;

public record PedidoResponseDTO(
        Long id,
        LocalDateTime dataCriacao,
        List<ItemPedido> produtos,
        Double precoTotal,
        StatusPedido statusPedido
) {
    public static PedidoResponseDTO fromDomain(Pedido pedido){
        return new PedidoResponseDTO(
                pedido.getId(),
                pedido.getDataCriacao(),
                pedido.getItens(),
                pedido.getPrecoTotal(),
                pedido.getStatusPedido()
        );
    }
}
