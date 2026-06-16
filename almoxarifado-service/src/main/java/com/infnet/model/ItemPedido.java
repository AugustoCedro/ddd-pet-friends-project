package com.infnet.model;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;


@Getter
@AllArgsConstructor
public class ItemPedido {

    private Long produtoId;

    private Integer quantidade;

    private BigDecimal preco;

    protected ItemPedido(){

    }
}