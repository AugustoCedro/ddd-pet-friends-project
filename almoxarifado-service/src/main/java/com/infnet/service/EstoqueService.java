package com.infnet.service;

import com.infnet.dtos.EstoqueRequestDTO;
import com.infnet.model.Estoque;
import com.infnet.repository.EstoqueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EstoqueService {

    private final EstoqueRepository repository;


    @Transactional
    public Estoque adicionarProdutoEstoque(EstoqueRequestDTO dto) {
        Estoque estoque = EstoqueRequestDTO.toDomain(dto);
        repository.save(estoque);
        return estoque;
    }

    public Estoque consultarEstoqueProduto(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    public List<Estoque> consultarEstoque(){
        return repository.findAll();
    }

    @Transactional
    public Estoque reservarProduto(Long id, Integer quantidade) {
        Estoque estoque = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        estoque.getQuantidade().reservarProduto(quantidade);
        return repository.save(estoque);
    }

    @Transactional
    public Estoque reporProduto(Long id, Integer quantidade) {
        Estoque estoque = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        estoque.getQuantidade().reporProduto(quantidade);
        return repository.save(estoque);
    }

    @Transactional
    public Estoque liberarProduto(Long id, Integer quantidade) {
        Estoque estoque = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        estoque.getQuantidade().liberarProduto(quantidade);
        return repository.save(estoque);
    }

}
