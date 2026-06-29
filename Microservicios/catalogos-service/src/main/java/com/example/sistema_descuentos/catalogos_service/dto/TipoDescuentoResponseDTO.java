package com.example.sistema_descuentos.catalogos_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "TipoDescuentoResponse", description = "Datos de salida de un tipo de descuento.")
public record TipoDescuentoResponseDTO(
        @Schema(description = "ID del tipo de descuento", example = "1")
        Integer id,
        @Schema(description = "Nombre del tipo", example = "Porcentaje")
        String tipo
) {
}
