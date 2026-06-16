package com.infnet.events;

public record EventoPedidoReservado(
        String eventId,
        Long pedidoId,
        String correlationId
) {

}
