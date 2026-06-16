package com.infnet.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tb_estoque")
@Getter
@Setter
public class Estoque {

    @Id
    private Long produtoId;

    private Quantidade quantidade;

    protected Estoque(){

    }

    public Estoque(Long produtoId, Quantidade quantidade){
        this.produtoId = produtoId;
        this.quantidade = quantidade;
    }

}
