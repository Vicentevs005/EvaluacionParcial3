package com.example.sistema_descuentos.ubicaciones_service.controller;

import com.example.sistema_descuentos.ubicaciones_service.dto.ComunaRequestDTO;
import com.example.sistema_descuentos.ubicaciones_service.dto.ComunaResponseDTO;
import com.example.sistema_descuentos.ubicaciones_service.dto.RegionRequestDTO;
import com.example.sistema_descuentos.ubicaciones_service.dto.RegionResponseDTO;
import com.example.sistema_descuentos.ubicaciones_service.exception.ApiError;
import com.example.sistema_descuentos.ubicaciones_service.service.UbicacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping
@Tag(name = "Ubicaciones", description = "Operaciones para administrar regiones y comunas.")
public class UbicacionController {

    private final UbicacionService ubicacionService;

    public UbicacionController(UbicacionService ubicacionService) {
        this.ubicacionService = ubicacionService;
    }

    @PostMapping("/api/v1/ubicaciones/regiones")
    @Operation(summary = "Crear región", description = "Registra una región disponible para el sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Región creada correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T19:02:20\",\"status\":400,\"message\":\"El nombre de la region es obligatorio\",\"path\":\"/api/v1/ubicaciones/regiones\"}"))),
            @ApiResponse(responseCode = "500", description = "Error interno del servicio",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T19:02:40\",\"status\":500,\"message\":\"Error interno del servidor\",\"path\":\"/api/v1/ubicaciones/regiones\"}")))
    })
    public RegionResponseDTO crearRegion(@Valid @RequestBody RegionRequestDTO request) {
        return ubicacionService.crearRegion(request);
    }

    @GetMapping("/api/v1/ubicaciones/regiones")
    @Operation(summary = "Listar regiones", description = "Obtiene el listado de regiones registradas.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente"),
            @ApiResponse(responseCode = "204", description = "No hay regiones registradas", content = @Content),
            @ApiResponse(responseCode = "500", description = "Error interno del servicio",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T19:03:00\",\"status\":500,\"message\":\"Error interno del servidor\",\"path\":\"/api/v1/ubicaciones/regiones\"}")))
    })
    public ResponseEntity<List<RegionResponseDTO>> listarRegiones() {
        List<RegionResponseDTO> regiones = ubicacionService.listarRegiones();
        if (regiones.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.ok(regiones);
    }

    @GetMapping("/internal/v1/ubicaciones/regiones/{id}")
    @Operation(summary = "Obtener región interna", description = "Retorna una región por ID para integración entre servicios.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Región encontrada"),
            @ApiResponse(responseCode = "404", description = "Región no encontrada"),
            @ApiResponse(responseCode = "500", description = "Error interno del servicio",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T19:03:20\",\"status\":500,\"message\":\"Error interno del servidor\",\"path\":\"/internal/v1/ubicaciones/regiones/1\"}")))
    })
    public RegionResponseDTO obtenerRegionInterna(
            @Parameter(description = "ID de la región", example = "1") @PathVariable Integer id) {
        return ubicacionService.obtenerRegion(id);
    }

    @PostMapping("/api/v1/ubicaciones/comunas")
    @Operation(summary = "Crear comuna", description = "Registra una comuna asociada a una región existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Comuna creada correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T19:03:40\",\"status\":400,\"message\":\"El nombre de la comuna es obligatorio\",\"path\":\"/api/v1/ubicaciones/comunas\"}"))),
            @ApiResponse(responseCode = "404", description = "Región no encontrada"),
            @ApiResponse(responseCode = "500", description = "Error interno del servicio",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T19:04:00\",\"status\":500,\"message\":\"Error interno del servidor\",\"path\":\"/api/v1/ubicaciones/comunas\"}")))
    })
    public ComunaResponseDTO crearComuna(@Valid @RequestBody ComunaRequestDTO request) {
        return ubicacionService.crearComuna(request);
    }

    @GetMapping("/api/v1/ubicaciones/comunas")
    @Operation(summary = "Listar comunas", description = "Obtiene el listado de comunas registradas.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente"),
            @ApiResponse(responseCode = "204", description = "No hay comunas registradas", content = @Content),
            @ApiResponse(responseCode = "500", description = "Error interno del servicio",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T19:04:20\",\"status\":500,\"message\":\"Error interno del servidor\",\"path\":\"/api/v1/ubicaciones/comunas\"}")))
    })
    public ResponseEntity<List<ComunaResponseDTO>> listarComunas() {
        List<ComunaResponseDTO> comunas = ubicacionService.listarComunas();
        if (comunas.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.ok(comunas);
    }

    @GetMapping("/internal/v1/ubicaciones/comunas/{id}")
    @Operation(summary = "Obtener comuna interna", description = "Retorna una comuna por ID para consumo interno.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Comuna encontrada"),
            @ApiResponse(responseCode = "404", description = "Comuna no encontrada"),
            @ApiResponse(responseCode = "500", description = "Error interno del servicio",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T19:04:40\",\"status\":500,\"message\":\"Error interno del servidor\",\"path\":\"/internal/v1/ubicaciones/comunas/1\"}")))
    })
    public ComunaResponseDTO obtenerComunaInterna(
            @Parameter(description = "ID de la comuna", example = "1") @PathVariable Integer id) {
        return ubicacionService.obtenerComuna(id);
    }
}
