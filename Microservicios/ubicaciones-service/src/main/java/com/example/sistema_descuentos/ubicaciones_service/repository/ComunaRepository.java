package com.example.sistema_descuentos.ubicaciones_service.repository;

import com.example.sistema_descuentos.ubicaciones_service.model.Comuna;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ComunaRepository extends JpaRepository<Comuna, Integer> {
}
