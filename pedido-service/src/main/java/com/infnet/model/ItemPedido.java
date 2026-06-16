package com.infnet.model;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;


@Embeddable
@Getter
@AllArgsConstructor
public class ItemPedido {

    private Long produtoId;

    private Integer quantidade;

    private Double preco;

    protected ItemPedido(){

    }
}