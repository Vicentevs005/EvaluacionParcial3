package com.example.sistema_descuentos.descuentos_service.repository;

import com.example.sistema_descuentos.descuentos_service.model.UsuarioDescuento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UsuarioDescuentoRepository extends JpaRepository<UsuarioDescuento, Integer> {
    List<UsuarioDescuento> findByUsuarioId(Integer usuarioId);
}
