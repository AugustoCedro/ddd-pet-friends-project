package com.infnet.model;

import com.infnet.model.enums.StatusEntrega;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "tb_entregas")
@Getter
@Setter
public class Entrega {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private Long pedidoId;

    private StatusEntrega statusEntrega;

    @Embedded
    private Endereco endereco;



    protected Entrega(){

    }

    public Entrega(Long pedidoId, Endereco endereco){
        this.pedidoId = pedidoId;
        this.endereco = endereco;
        this.statusEntrega = StatusEntrega.EM_TRANSITO;
    }

}
