package com.infnet.repository;


import com.infnet.model.Estoque;
import org.springframework.data.jpa.repository.JpaRepository;



public interface EstoqueRepository extends JpaRepository<Estoque, Long> {
}
