package com.example.sistema_descuentos.descuentos_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "DescuentoResponse", description = "Datos de salida de un descuento.")
public record DescuentoResponseDTO(
        @Schema(description = "ID del descuento", example = "1")
        Integer id,
        @Schema(description = "Descripción del descuento", example = "Descuento de bienvenida")
        String descripcion,
        @Schema(description = "Valor porcentual del descuento", example = "15.0")
        Double valorDescuento,
        @Schema(description = "ID de la franquicia", example = "1")
        Integer idFranquicia,
        @Schema(description = "ID del tipo de descuento", example = "2")
        Integer idTipoDescuento,
        @Schema(description = "ID de la comuna", example = "3")
        Integer idComuna
) {
}
