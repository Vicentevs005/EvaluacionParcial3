package com.example.sistema_descuentos.ubicaciones_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Schema(name = "ComunaRequest", description = "Datos requeridos para crear una comuna.")
public record ComunaRequestDTO(
        @NotBlank(message = "El nombre de la comuna es obligatorio")
        @Schema(description = "Nombre de la comuna", example = "Providencia")
        String nombre,
        @NotNull(message = "La region es obligatoria")
        @Schema(description = "ID de la región asociada", example = "1")
        Integer idRegion
) {
}
