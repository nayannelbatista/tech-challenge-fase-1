package com.restaurantes.sistema.repository;

import com.restaurantes.sistema.model.Dono;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DonoRepository extends JpaRepository<Dono, Long> {
}
