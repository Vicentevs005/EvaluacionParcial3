package com.example.sistema_descuentos.usuarios_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(name = "NivelRequest", description = "Datos requeridos para crear un nivel.")
public record NivelRequestDTO(
        @NotBlank(message = "El nombre del nivel es obligatorio")
        @Schema(description = "Nombre del nivel de usuario", example = "Gold")
        String nombreNivel
) {
}
