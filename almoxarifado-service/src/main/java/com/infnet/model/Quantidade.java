package com.infnet.model;

import com.infnet.exception.QuantidadeIndisponivelException;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class Quantidade {

    private Integer quantidadeDisponivel;
    private Integer quantidadeReservada;

    protected Quantidade() {

    }

    public Quantidade(Integer quantidade) {
        this.quantidadeDisponivel = quantidade;
        this.quantidadeReservada = 0;
    }

    public void reservarProduto(Integer quantidade){
        if(quantidadeDisponivel < quantidade){
            throw new QuantidadeIndisponivelException("Quantidade a ser reservada é maior que a quantidade disponivel");
        }
        quantidadeDisponivel -= quantidade;
        quantidadeReservada += quantidade;
    }

    public void reporProduto(Integer quantidade){
        if(quantidade <= 0){
            throw new QuantidadeIndisponivelException("Quantidade para repor não deve ser nulo ou negativo");
        }
        quantidadeDisponivel += quantidade;
    }

    public void liberarProduto(Integer quantidade){
        if(quantidadeReservada < quantidade){
            throw new QuantidadeIndisponivelException("Quantidade a ser liberada é maior que a quantidade reservada");
        }
        quantidadeReservada -= quantidade;
        quantidadeDisponivel += quantidade;
    }
}
