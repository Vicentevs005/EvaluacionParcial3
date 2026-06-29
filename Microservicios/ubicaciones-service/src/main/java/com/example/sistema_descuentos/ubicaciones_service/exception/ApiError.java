package com.example.sistema_descuentos.ubicaciones_service.exception;

import java.time.LocalDateTime;

public record ApiError(
        LocalDateTime timestamp,
        int status,
        String message,
        String path
) {
}
