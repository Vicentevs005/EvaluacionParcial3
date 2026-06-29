package com.example.sistema_descuentos.integraciones_service.controller;

import com.example.sistema_descuentos.integraciones_service.dto.UsuarioExternoDTO;
import com.example.sistema_descuentos.integraciones_service.service.IntegracionExternaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping
@Tag(name = "Integraciones", description = "Operaciones para consumo de proveedores externos.")
public class IntegracionController {

    private final IntegracionExternaService integracionExternaService;

    public IntegracionController(IntegracionExternaService integracionExternaService) {
        this.integracionExternaService = integracionExternaService;
    }

    @GetMapping("/api/v1/integraciones/usuarios-externos/{id}")
    @Operation(summary = "Consultar usuario externo", description = "Obtiene un usuario externo desde proveedor remoto.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuario externo obtenido"),
            @ApiResponse(responseCode = "404", description = "Usuario externo no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error de integración externa")
    })
    public Mono<UsuarioExternoDTO> obtenerUsuarioExterno(
            @Parameter(description = "ID del usuario externo", example = "1") @PathVariable Integer id) {
        return integracionExternaService.obtenerUsuarioExterno(id);
    }

    @GetMapping("/internal/v1/integraciones/usuarios-externos/{id}")
    @Operation(summary = "Consultar usuario externo interno", description = "Endpoint interno para consultar usuario externo.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuario externo obtenido"),
            @ApiResponse(responseCode = "404", description = "Usuario externo no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error de integración externa")
    })
    public Mono<UsuarioExternoDTO> obtenerUsuarioExternoInterno(
            @Parameter(description = "ID del usuario externo", example = "1") @PathVariable Integer id) {
        return integracionExternaService.obtenerUsuarioExterno(id);
    }
}
