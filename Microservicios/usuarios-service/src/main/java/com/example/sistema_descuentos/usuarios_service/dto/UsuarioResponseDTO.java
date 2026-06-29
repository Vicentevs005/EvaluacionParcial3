package com.example.sistema_descuentos.usuarios_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "UsuarioResponse", description = "Datos de salida de un usuario.")
public record UsuarioResponseDTO(
        @Schema(description = "ID del usuario", example = "1")
        Integer id,
        @Schema(description = "RUT del usuario", example = "12.345.678-9")
        String rut,
        @Schema(description = "Nombre del usuario", example = "Juan Perez")
        String nombre,
        @Schema(description = "ID de la comuna", example = "2")
        Integer idComuna,
        @Schema(description = "ID del nivel", example = "1")
        Integer idNivel,
        @Schema(description = "Nombre del nivel", example = "Gold")
        String nombreNivel
) {
}
