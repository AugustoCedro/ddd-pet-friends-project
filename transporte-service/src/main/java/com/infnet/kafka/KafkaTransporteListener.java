package com.infnet.kafka;

import com.infnet.events.EventoPedidoEmPreparacao;
import com.infnet.service.EntregaService;
import com.sun.jdi.connect.spi.TransportService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class KafkaTransporteListener {

    private final KafkaService kafkaService;
    private final EntregaService service;
    private static final Logger log = LoggerFactory.getLogger(KafkaTransporteListener.class);

    @Transactional
    @KafkaListener(topics = "petfriends.pedido.preparacao")
    public void receberEventoPedidoEmPreparacao(EventoPedidoEmPreparacao evento){
        log.info("Evento de Pedido em Preparação recebido com sucesso");
        service.processarEntrega(evento.pedidoId(),evento.endereco());
    }
}
