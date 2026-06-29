package com.example.sistema_descuentos.catalogos_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(name = "FranquiciaRequest", description = "Datos requeridos para crear una franquicia.")
public record FranquiciaRequestDTO(
        @NotBlank(message = "El nombre de la franquicia es obligatorio")
        @Schema(description = "Nombre de la empresa/franquicia", example = "Tienda Demo")
        String nombreEmpresa
) {
}
