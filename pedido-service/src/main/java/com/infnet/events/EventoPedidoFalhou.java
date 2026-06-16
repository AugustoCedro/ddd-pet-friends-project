package com.infnet.events;

public record EventoPedidoFalhou(
        String eventId,
        Long pedidoId,
        String mensagem,
        String correlationId
) {
}
