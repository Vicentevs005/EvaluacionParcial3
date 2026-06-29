package com.example.sistema_descuentos.catalogos_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "FranquiciaResponse", description = "Datos de salida de una franquicia.")
public record FranquiciaResponseDTO(
        @Schema(description = "ID de la franquicia", example = "1")
        Integer id,
        @Schema(description = "Nombre de la empresa/franquicia", example = "Tienda Demo")
        String nombreEmpresa
) {
}
