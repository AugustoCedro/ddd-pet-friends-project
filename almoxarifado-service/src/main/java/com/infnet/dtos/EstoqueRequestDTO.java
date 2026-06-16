package com.infnet.dtos;

import com.infnet.model.Estoque;
import com.infnet.model.Quantidade;

public record EstoqueRequestDTO(
        Long produtoId,
        Integer quantidade
) {
    public static Estoque toDomain(EstoqueRequestDTO dto){
        Quantidade quantidade = new Quantidade(dto.quantidade);
        return new Estoque(
                dto.produtoId(),
                quantidade
        );
    }
}
