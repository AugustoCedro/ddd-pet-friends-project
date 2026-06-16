package com.infnet.events;

import java.util.UUID;

public record EventoPedidoReservado(
        String eventId,
        Long pedidoId,
        String correlationId
) {
    public static EventoPedidoReservado criarEvento(Long pedidoId){
        String correlationId = UUID.randomUUID().toString();
        return new EventoPedidoReservado(
                UUID.randomUUID().toString(),
                pedidoId,
                correlationId
        );
    }
}
