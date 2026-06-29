package com.example.sistema_descuentos.catalogos_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(name = "TipoDescuentoRequest", description = "Datos requeridos para crear un tipo de descuento.")
public record TipoDescuentoRequestDTO(
        @NotBlank(message = "El tipo de descuento es obligatorio")
        @Schema(description = "Nombre del tipo de descuento", example = "Porcentaje")
        String tipo
) {
}
