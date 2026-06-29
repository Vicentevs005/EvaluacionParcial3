package com.example.sistema_descuentos.descuentos_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

@Schema(name = "HistorialDescuento", description = "Registro histórico de aplicación de descuentos.")
public record HistorialDescuentoDTO(
        @Schema(description = "ID del usuario", example = "1")
        Integer idUsuario,
        @Schema(description = "ID del descuento", example = "2")
        Integer idDescuento,
        @Schema(description = "Fecha y hora de aplicación", example = "2026-06-28T19:15:30")
        LocalDateTime fechaAplicacion
) {
}
