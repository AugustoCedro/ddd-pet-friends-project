package com.infnet.events;

import com.infnet.model.ItemPedido;

import java.util.List;

public record EventoPedidoCriado(
        String eventId,
        Long pedidoId,
        List<ItemPedido> itens,
        String correlationId
){

}