package com.infnet.events;

import com.infnet.model.Endereco;
import com.infnet.model.enums.StatusEntrega;

public record EventoPedidoEmPreparacao(
        String eventId,
        Long pedidoId,
        Endereco endereco,
        String correlationId
) {

}