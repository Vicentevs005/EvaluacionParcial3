package com.example.sistema_descuentos.ubicaciones_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(name = "RegionRequest", description = "Datos requeridos para crear una región.")
public record RegionRequestDTO(
        @NotBlank(message = "El nombre de la region es obligatorio")
        @Schema(description = "Nombre de la región", example = "Metropolitana")
        String nombre
) {
}
