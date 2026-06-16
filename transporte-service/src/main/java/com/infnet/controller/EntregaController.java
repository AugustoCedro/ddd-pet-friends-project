package com.infnet.controller;

import com.infnet.model.Entrega;
import com.infnet.service.EntregaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/entregas")
@RequiredArgsConstructor
public class EntregaController {

    private final EntregaService service;

    @GetMapping
    public ResponseEntity<List<Entrega>> getEntregas(){
        List<Entrega> entregas = service.getEntregas();
        return ResponseEntity.ok().body(entregas);
    }


}
