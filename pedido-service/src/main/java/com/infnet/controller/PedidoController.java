package com.infnet.controller;

import com.infnet.dtos.EnderecoRequestDTO;
import com.infnet.dtos.PedidoRequestDTO;
import com.infnet.dtos.PedidoResponseDTO;
import com.infnet.model.Pedido;
import com.infnet.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService service;

    @PostMapping
    public ResponseEntity<PedidoResponseDTO> criarPedido(@RequestBody PedidoRequestDTO dto){
        Pedido pedido = service.criarPedido(dto);
        return ResponseEntity.ok().body(PedidoResponseDTO.fromDomain(pedido));
    }

    @PostMapping("/{id}/entrega")
    public ResponseEntity<Void> processarPedido(@PathVariable("id") Long id,
                                                         @RequestBody EnderecoRequestDTO dto){
        service.enviarParaTransportadora(id,dto);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponseDTO> buscarPedido(@PathVariable("id") Long id){
        Pedido pedido = service.buscarPedido(id);
        return ResponseEntity.ok().body(PedidoResponseDTO.fromDomain(pedido));
    }

    @GetMapping
    public ResponseEntity<List<PedidoResponseDTO>> buscarPedido(){
        List<Pedido> pedidoList = service.buscarPedidos();
        return ResponseEntity.ok().body(pedidoList.stream().map(PedidoResponseDTO::fromDomain).toList());
    }

}
