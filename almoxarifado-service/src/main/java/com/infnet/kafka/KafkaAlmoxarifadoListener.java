package com.infnet.kafka;

import com.infnet.events.EventoPedidoCriado;
import com.infnet.exception.QuantidadeIndisponivelException;
import com.infnet.model.Estoque;
import com.infnet.model.ItemPedido;
import com.infnet.service.EstoqueService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class KafkaAlmoxarifadoListener {

    private final KafkaService kafkaService;
    private final EstoqueService service;
    private static final Logger log = LoggerFactory.getLogger(KafkaAlmoxarifadoListener.class);

    @Transactional
    @KafkaListener(topics = "petfriends.pedido.criado")
    public void receberEventoPedidoCriado(EventoPedidoCriado evento){
        log.info("Evento de Criação de Pedido recebido com sucesso");
        try{
            for(ItemPedido produto : evento.itens()){
                Estoque estoqueProduto = service.consultarEstoqueProduto(produto.getProdutoId());
                estoqueProduto.getQuantidade().reservarProduto(produto.getQuantidade());
            }
            kafkaService.enviarEventoPedidoReservado(evento.pedidoId());
        }catch (QuantidadeIndisponivelException ex){
            kafkaService.enviarEventoPedidoFalhou(evento.pedidoId(), ex.getMessage());
        }
    }

}
