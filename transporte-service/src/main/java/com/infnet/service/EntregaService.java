package com.infnet.service;

import com.infnet.events.EventoPedidoEmPreparacao;
import com.infnet.model.Endereco;
import com.infnet.model.Entrega;
import com.infnet.repository.EntregaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EntregaService {

    private final EntregaRepository repository;

    @Transactional
    public void processarEntrega(Long id, Endereco endereco){
        Entrega entrega = new Entrega(id, endereco);
        repository.save(entrega);
    }

    public List<Entrega> getEntregas() {
        return repository.findAll();
    }
}
