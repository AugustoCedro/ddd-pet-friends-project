package com.infnet.events;

import com.infnet.model.ItemPedido;

import java.util.List;
import java.util.UUID;

public record EventoPedidoCriado(
        String eventId,
        Long pedidoId,
        List<ItemPedido> itens,
        String correlationId
) {
    public static EventoPedidoCriado criarEvento(Long pedidoId, List<ItemPedido> itens){
        String correlationId = UUID.randomUUID().toString();
        return new EventoPedidoCriado(
                UUID.randomUUID().toString(),
                pedidoId,
                itens,
                correlationId
        );
    }
}
