package com.example.sistema_descuentos.descuentos_service.client.dto;

public record UsuarioElegibilidadClientDTO(
        Integer idUsuario,
        Integer idNivel,
        String nivel,
        Integer idComuna
) {
}
