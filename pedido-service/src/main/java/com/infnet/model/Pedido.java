package com.infnet.model;

import com.infnet.model.enums.StatusPedido;
import jakarta.persistence.*;
import lombok.Generated;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tb_pedidos")
@Getter
@Setter
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime dataCriacao;

    @ElementCollection
    private List<ItemPedido> itens = new ArrayList<>();

    private Double precoTotal;

    @Enumerated(EnumType.STRING)
    private StatusPedido statusPedido;

    protected Pedido(){

    }

    public Pedido(List<ItemPedido> itens){
        this.dataCriacao = LocalDateTime.now();
        this.itens = itens;
        this.precoTotal = itens.stream()
                .map(i -> i.getPreco() * i.getQuantidade())
                .reduce(0.0, Double::sum);
        this.statusPedido = StatusPedido.NOVO;
    }

}
