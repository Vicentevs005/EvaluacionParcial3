package com.example.sistema_descuentos.ubicaciones_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "RegionResponse", description = "Datos de salida de una región.")
public record RegionResponseDTO(
        @Schema(description = "ID de la región", example = "1")
        Integer id,
        @Schema(description = "Nombre de la región", example = "Metropolitana")
        String nombre
) {
}
