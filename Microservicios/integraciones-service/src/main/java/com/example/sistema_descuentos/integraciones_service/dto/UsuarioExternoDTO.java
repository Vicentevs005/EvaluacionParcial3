package com.example.sistema_descuentos.integraciones_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "UsuarioExterno", description = "Usuario obtenido desde API externa.")
public record UsuarioExternoDTO(
        @Schema(description = "ID del usuario externo", example = "1")
        Integer id,
        @Schema(description = "Nombre del usuario externo", example = "Leanne Graham")
        String name,
        @Schema(description = "Email del usuario externo", example = "leanne@example.com")
        String email
) {
}
