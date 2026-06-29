package com.example.sistema_descuentos.descuentos_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Schema(name = "DescuentoRequest", description = "Datos requeridos para crear un descuento.")
public record DescuentoRequestDTO(
        @NotNull(message = "El valor del descuento es obligatorio")
        @Positive(message = "El descuento debe ser mayor a 0")
        @Schema(description = "Valor porcentual del descuento", example = "15.0")
        Double valorDescuento,
        @NotBlank(message = "La descripcion es obligatoria")
        @Schema(description = "Descripción del descuento", example = "Descuento de bienvenida")
        String descripcion,
        @NotNull(message = "La franquicia es obligatoria")
        @Schema(description = "ID de la franquicia", example = "1")
        Integer idFranquicia,
        @NotNull(message = "El tipo de descuento es obligatorio")
        @Schema(description = "ID del tipo de descuento", example = "2")
        Integer idTipoDescuento,
        @NotNull(message = "La comuna es obligatoria")
        @Schema(description = "ID de la comuna", example = "3")
        Integer idComuna
) {
}
