package com.restaurantes.sistema.repository;

import com.restaurantes.sistema.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
