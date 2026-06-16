package com.infnet.events;

import java.util.UUID;

public record EventoPedidoFalhou (
    String eventId,
    Long pedidoId,
    String mensagem,
    String correlationId
) {
        public static EventoPedidoFalhou criarEvento(Long pedidoId,String mensagem){
            String correlationId = UUID.randomUUID().toString();
            return new EventoPedidoFalhou(
                    UUID.randomUUID().toString(),
                    pedidoId,
                    mensagem,
                    correlationId
            );
        }
    }
