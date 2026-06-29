package com.example.sistema_descuentos.usuarios_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "NivelResponse", description = "Datos de salida de un nivel.")
public record NivelResponseDTO(
        @Schema(description = "ID del nivel", example = "1")
        Integer id,
        @Schema(description = "Nombre del nivel", example = "Gold")
        String nombreNivel
) {
}
