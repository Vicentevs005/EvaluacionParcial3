package com.example.sistema_descuentos.descuentos_service.client;

import com.example.sistema_descuentos.descuentos_service.client.dto.UsuarioElegibilidadClientDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "usuarios-service")
public interface UsuariosClient {

    @GetMapping("/internal/v1/usuarios/{id}/elegibilidad")
    UsuarioElegibilidadClientDTO obtenerElegibilidad(@PathVariable("id") Integer idUsuario);
}
