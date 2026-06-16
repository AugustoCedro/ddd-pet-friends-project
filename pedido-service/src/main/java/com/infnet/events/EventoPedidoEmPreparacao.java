package com.infnet.events;

import com.infnet.model.Endereco;
import com.infnet.model.ItemPedido;
import com.infnet.model.enums.StatusPedido;

import java.util.List;
import java.util.UUID;

public record EventoPedidoEmPreparacao(
        String eventId,
        Long pedidoId,
        Endereco endereco,
        String correlationId
) {
    public static EventoPedidoEmPreparacao criarEvento(Long pedidoId, Endereco endereco) {
        String correlationId = UUID.randomUUID().toString();
        return new EventoPedidoEmPreparacao(
                UUID.randomUUID().toString(),
                pedidoId,
                endereco,
                correlationId
        );
    }
}

