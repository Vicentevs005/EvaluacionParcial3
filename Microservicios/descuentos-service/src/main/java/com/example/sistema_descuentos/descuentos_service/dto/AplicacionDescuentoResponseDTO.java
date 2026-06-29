package com.example.sistema_descuentos.descuentos_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

@Schema(name = "AplicacionDescuentoResponse", description = "Resultado de aplicar un descuento.")
public record AplicacionDescuentoResponseDTO(
        @Schema(description = "ID del usuario", example = "1")
        Integer idUsuario,
        @Schema(description = "ID del descuento", example = "2")
        Integer idDescuento,
        @Schema(description = "Fecha y hora de aplicación", example = "2026-06-28T19:15:30")
        LocalDateTime fechaAplicacion,
        @Schema(description = "Mensaje de resultado", example = "Descuento aplicado correctamente")
        String mensaje
) {
}
