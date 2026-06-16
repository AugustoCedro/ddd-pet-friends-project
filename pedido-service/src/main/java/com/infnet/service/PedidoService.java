package com.infnet.service;

import com.infnet.dtos.EnderecoRequestDTO;
import com.infnet.dtos.PedidoRequestDTO;
import com.infnet.exceptions.PedidoNaoEncontradoException;
import com.infnet.kafka.KafkaService;
import com.infnet.model.Endereco;
import com.infnet.model.Pedido;
import com.infnet.model.enums.StatusPedido;
import com.infnet.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final KafkaService kafkaService;
    private final PedidoRepository repository;

    @Transactional
    public Pedido criarPedido(PedidoRequestDTO dto) {
        Pedido pedido = PedidoRequestDTO.toDomain(dto);
        repository.save(pedido);
        kafkaService.enviarEventoPedidoCriado(pedido.getId(),pedido.getItens());
        return pedido;
    }

    public Pedido buscarPedido(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new PedidoNaoEncontradoException("Pedido Não encontrado"));
    }

    public List<Pedido> buscarPedidos() {
        return repository.findAll();
    }

    @Transactional
    public void enviarParaTransportadora(Long id, EnderecoRequestDTO dto) {
        Pedido pedido = repository.findById(id)
                .orElseThrow(() -> new PedidoNaoEncontradoException("Pedido Não encontrado"));
        if(pedido.getStatusPedido() != StatusPedido.CANCELADO){
            Endereco endereco = EnderecoRequestDTO.toDomain(dto);
            kafkaService.enviarEventoPedidoEmPreparacao(id,endereco);
            pedido.setStatusPedido(StatusPedido.EM_TRANSITO);
        }
    }
}
