package com.infnet.dtos;

import com.infnet.model.Estoque;

public record EstoqueResponseDTO(
        Long produtoId,
        Integer quantidadeDisponivel,
        Integer quantidadeReservada
) {
    public static EstoqueResponseDTO fromDomain(Estoque estoque){
        return new EstoqueResponseDTO(
                estoque.getProdutoId(),
                estoque.getQuantidade().getQuantidadeDisponivel(),
                estoque.getQuantidade().getQuantidadeReservada()
        );
    }
}
