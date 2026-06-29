package com.example.sistema_descuentos.descuentos_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

@Schema(name = "AplicarDescuentoRequest", description = "Datos requeridos para aplicar un descuento a un usuario.")
public record AplicarDescuentoDTO(
        @NotNull(message = "El id del usuario es obligatorio")
        @Schema(description = "ID del usuario", example = "1")
        Integer idUsuario,
        @NotNull(message = "El id del descuento es obligatorio")
        @Schema(description = "ID del descuento", example = "2")
        Integer idDescuento
) {
}
