package com.example.sistema_descuentos.descuentos_service.repository;

import com.example.sistema_descuentos.descuentos_service.model.Descuento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DescuentoRepository extends JpaRepository<Descuento, Integer> {
}
