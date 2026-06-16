package com.infnet.controller;

import com.infnet.dtos.EstoqueRequestDTO;
import com.infnet.dtos.EstoqueResponseDTO;
import com.infnet.model.Estoque;
import com.infnet.service.EstoqueService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estoque")
@RequiredArgsConstructor
public class EstoqueController {

    private final EstoqueService service;

    //TESTE
    @PostMapping("/produtos")
    public ResponseEntity<EstoqueResponseDTO> adicionarProdutoEstoque(@RequestBody EstoqueRequestDTO dto){
        Estoque estoque = service.adicionarProdutoEstoque(dto);
        return ResponseEntity.ok().body(EstoqueResponseDTO.fromDomain(estoque));
    }

    @GetMapping("/produtos/{id}")
    public ResponseEntity<EstoqueResponseDTO> consultarEstoqueProduto(
            @PathVariable("id") Long id
    ) {
        Estoque estoque = service.consultarEstoqueProduto(id);
        return ResponseEntity.ok().body(EstoqueResponseDTO.fromDomain(estoque));
    }

    @GetMapping("/produtos")
    public ResponseEntity<List<EstoqueResponseDTO>> consultarEstoque() {
        List<Estoque> estoqueList = service.consultarEstoque();
        return ResponseEntity.ok().body(estoqueList.stream().map(EstoqueResponseDTO::fromDomain).toList());
    }

    @PutMapping("/produtos/reservar/{id}")
    public ResponseEntity<EstoqueResponseDTO> reservarEstoqueProduto(
            @PathVariable("id") Long id,
            @RequestParam("quantidade") Integer quantidade
    ) {
        Estoque estoque = service.reservarProduto(id, quantidade);
        return ResponseEntity.ok().body(EstoqueResponseDTO.fromDomain(estoque));
    }

    @PutMapping("/produtos/repor/{id}")
    public ResponseEntity<EstoqueResponseDTO> reporEstoqueProduto(
            @PathVariable("id") Long id,
            @RequestParam("quantidade") Integer quantidade
    ) {
        Estoque estoque = service.reporProduto(id, quantidade);
        return ResponseEntity.ok().body(EstoqueResponseDTO.fromDomain(estoque));
    }

    @PutMapping("/produtos/liberar/{id}")
    public ResponseEntity<EstoqueResponseDTO> liberarReservaProduto(
            @PathVariable("id") Long id,
            @RequestParam("quantidade") Integer quantidade
    ) {
        Estoque estoque = service.liberarProduto(id, quantidade);
        return ResponseEntity.ok().body(EstoqueResponseDTO.fromDomain(estoque));
    }
}
