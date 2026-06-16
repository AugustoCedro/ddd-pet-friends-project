package com.infnet.kafka;

import com.infnet.events.EventoPedidoFalhou;
import com.infnet.events.EventoPedidoReservado;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class KafkaService {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private static final Logger log = LoggerFactory.getLogger(KafkaService.class);

    private void enviarEvento(EventoPedidoReservado event){
        log.info("Evento de Pedido Reservado Enviado com sucesso");
        kafkaTemplate.send("petfriends.pedido.reservado",
                String.valueOf(event.eventId()),
                event
        );
    }

    private void enviarEventoFalhou(EventoPedidoFalhou event){
        log.warn("Evento de Pedido com Falha Enviado com sucesso");
        kafkaTemplate.send("petfriends.pedido.falhou",
                String.valueOf(event.eventId()),
                event
        );
    }

    public void enviarEventoPedidoReservado(Long pedidoId){
        EventoPedidoReservado evento = EventoPedidoReservado.criarEvento(pedidoId);
        enviarEvento(evento);
    }

    public void enviarEventoPedidoFalhou(Long pedidoId, String mensagem){
        EventoPedidoFalhou evento = EventoPedidoFalhou.criarEvento(pedidoId, mensagem);
        enviarEventoFalhou(evento);
    }
}
