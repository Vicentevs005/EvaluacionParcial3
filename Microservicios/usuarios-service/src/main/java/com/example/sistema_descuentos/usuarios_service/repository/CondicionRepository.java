package com.example.sistema_descuentos.usuarios_service.repository;

import com.example.sistema_descuentos.usuarios_service.model.Condicion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CondicionRepository extends JpaRepository<Condicion, Integer> {
}
