package com.example.sistema_descuentos.usuarios_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "UsuarioElegibilidad", description = "Información interna de elegibilidad del usuario.")
public record UsuarioElegibilidadDTO(
        @Schema(description = "ID del usuario", example = "1")
        Integer idUsuario,
        @Schema(description = "ID del nivel", example = "1")
        Integer idNivel,
        @Schema(description = "Nombre del nivel", example = "Gold")
        String nivel,
        @Schema(description = "ID de la comuna", example = "2")
        Integer idComuna
) {
}
