package com.example.sistema_descuentos.usuarios_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Schema(name = "UsuarioRequest", description = "Datos requeridos para crear o actualizar un usuario.")
public record UsuarioRequestDTO(
        @NotBlank(message = "El rut es obligatorio")
        @Schema(description = "RUT del usuario", example = "12.345.678-9")
        String rut,
        @NotBlank(message = "El nombre es obligatorio")
        @Schema(description = "Nombre completo del usuario", example = "Juan Perez")
        String nombre,
        @NotNull(message = "El id de comuna es obligatorio")
        @Schema(description = "ID de la comuna asociada", example = "2")
        Integer idComuna,
        @NotNull(message = "El nivel es obligatorio")
        @Schema(description = "ID del nivel asignado", example = "1")
        Integer idNivel
) {
}
