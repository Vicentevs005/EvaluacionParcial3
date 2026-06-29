package com.example.sistema_descuentos.usuarios_service.repository;

import com.example.sistema_descuentos.usuarios_service.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    Optional<Usuario> findByRut(String rut);
}
