package com.infnet.kafka;

import com.infnet.events.EventoPedidoCriado;
import com.infnet.events.EventoPedidoEmPreparacao;
import com.infnet.model.Endereco;
import com.infnet.model.ItemPedido;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class KafkaService {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private static final Logger log = LoggerFactory.getLogger(KafkaService.class);

    private void enviarEventoPedidoCriado(EventoPedidoCriado event){
        log.info("Evento de Criacao de Pedido Enviado com sucesso");
        kafkaTemplate.send("petfriends.pedido.criado",
                String.valueOf(event.eventId()),
                event
        );
    }

    private void enviarEventoPedidoEmPreparacao(EventoPedidoEmPreparacao event){
        log.info("Evento de Preparacao de Pedido Enviado com sucesso");
        kafkaTemplate.send("petfriends.pedido.preparacao",
                String.valueOf(event.eventId()),
                event
        );
    }


    public void enviarEventoPedidoCriado (Long pedidoId, List<ItemPedido> produtos){
        EventoPedidoCriado evento = EventoPedidoCriado.criarEvento(pedidoId,produtos);
        enviarEventoPedidoCriado(evento);
    }

    public void enviarEventoPedidoEmPreparacao(Long pedidoId, Endereco endereco){
        EventoPedidoEmPreparacao evento = EventoPedidoEmPreparacao.criarEvento(pedidoId, endereco);
        enviarEventoPedidoEmPreparacao(evento);
    }


}
