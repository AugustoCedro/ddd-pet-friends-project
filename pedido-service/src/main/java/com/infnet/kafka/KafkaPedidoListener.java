package com.infnet.kafka;


import com.infnet.events.EventoPedidoCriado;
import com.infnet.events.EventoPedidoFalhou;
import com.infnet.events.EventoPedidoReservado;
import com.infnet.model.ItemPedido;
import com.infnet.model.Pedido;
import com.infnet.model.enums.StatusPedido;
import com.infnet.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class KafkaPedidoListener {

    private final KafkaService kafkaService;
    private final PedidoService service;
    private static final Logger log = LoggerFactory.getLogger(KafkaPedidoListener.class);

    @Transactional
    @KafkaListener(topics = "petfriends.pedido.reservado")
    public void receberEventoPedidoReservado(EventoPedidoReservado evento){
        log.info("Evento de Pedido Reservado recebido com sucesso");
        Pedido pedido = service.buscarPedido(evento.pedidoId());
        pedido.setStatusPedido(StatusPedido.EM_PREPARACAO);
    }

    @Transactional
    @KafkaListener(topics = "petfriends.pedido.falhou")
    public void receberPedidoFalhou(EventoPedidoFalhou evento){

        log.warn("Falha na reserva do produtos do pedido: {}", evento.pedidoId());

        Pedido pedido = service.buscarPedido(evento.pedidoId());

        pedido.setStatusPedido(StatusPedido.CANCELADO);
    }

}
