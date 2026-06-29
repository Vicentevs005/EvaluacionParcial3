package com.example.sistema_descuentos.ubicaciones_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "ComunaResponse", description = "Datos de salida de una comuna.")
public record ComunaResponseDTO(
        @Schema(description = "ID de la comuna", example = "2")
        Integer id,
        @Schema(description = "Nombre de la comuna", example = "Providencia")
        String nombre,
        @Schema(description = "ID de la región", example = "1")
        Integer idRegion,
        @Schema(description = "Nombre de la región", example = "Metropolitana")
        String nombreRegion
) {
}
