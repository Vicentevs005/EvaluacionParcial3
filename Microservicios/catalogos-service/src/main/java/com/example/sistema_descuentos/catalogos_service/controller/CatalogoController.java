package com.example.sistema_descuentos.catalogos_service.controller;

import com.example.sistema_descuentos.catalogos_service.dto.FranquiciaRequestDTO;
import com.example.sistema_descuentos.catalogos_service.dto.FranquiciaResponseDTO;
import com.example.sistema_descuentos.catalogos_service.dto.TipoDescuentoRequestDTO;
import com.example.sistema_descuentos.catalogos_service.dto.TipoDescuentoResponseDTO;
import com.example.sistema_descuentos.catalogos_service.exception.ApiError;
import com.example.sistema_descuentos.catalogos_service.service.CatalogoService;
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
@Tag(name = "Catalogos", description = "Operaciones de catálogos de franquicias y tipos de descuento.")
public class CatalogoController {

    private final CatalogoService catalogoService;

    public CatalogoController(CatalogoService catalogoService) {
        this.catalogoService = catalogoService;
    }

    @PostMapping("/api/v1/catalogos/franquicias")
    @Operation(summary = "Crear franquicia", description = "Registra una nueva franquicia.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Franquicia creada correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T19:05:00\",\"status\":400,\"message\":\"El nombre de la franquicia es obligatorio\",\"path\":\"/api/v1/catalogos/franquicias\"}"))),
            @ApiResponse(responseCode = "500", description = "Error interno del servicio",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T19:05:20\",\"status\":500,\"message\":\"Error interno del servidor\",\"path\":\"/api/v1/catalogos/franquicias\"}")))
    })
    public FranquiciaResponseDTO crearFranquicia(@Valid @RequestBody FranquiciaRequestDTO request) {
        return catalogoService.crearFranquicia(request);
    }

    @GetMapping("/api/v1/catalogos/franquicias")
    @Operation(summary = "Listar franquicias", description = "Obtiene el listado de franquicias.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente"),
            @ApiResponse(responseCode = "204", description = "No hay franquicias registradas", content = @Content),
            @ApiResponse(responseCode = "500", description = "Error interno del servicio",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T19:05:40\",\"status\":500,\"message\":\"Error interno del servidor\",\"path\":\"/api/v1/catalogos/franquicias\"}")))
    })
    public ResponseEntity<List<FranquiciaResponseDTO>> listarFranquicias() {
        List<FranquiciaResponseDTO> franquicias = catalogoService.listarFranquicias();
        if (franquicias.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.ok(franquicias);
    }

    @GetMapping("/internal/v1/catalogos/franquicias/{id}")
    @Operation(summary = "Obtener franquicia interna", description = "Retorna una franquicia por ID para uso interno.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Franquicia encontrada"),
            @ApiResponse(responseCode = "404", description = "Franquicia no encontrada"),
            @ApiResponse(responseCode = "500", description = "Error interno del servicio",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T19:06:00\",\"status\":500,\"message\":\"Error interno del servidor\",\"path\":\"/internal/v1/catalogos/franquicias/1\"}")))
    })
    public FranquiciaResponseDTO obtenerFranquiciaInterna(
            @Parameter(description = "ID de la franquicia", example = "1") @PathVariable Integer id) {
        return catalogoService.obtenerFranquicia(id);
    }

    @PostMapping("/api/v1/catalogos/tipos-descuento")
    @Operation(summary = "Crear tipo de descuento", description = "Registra un nuevo tipo de descuento.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tipo de descuento creado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T19:06:20\",\"status\":400,\"message\":\"El tipo de descuento es obligatorio\",\"path\":\"/api/v1/catalogos/tipos-descuento\"}"))),
            @ApiResponse(responseCode = "500", description = "Error interno del servicio",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T19:06:40\",\"status\":500,\"message\":\"Error interno del servidor\",\"path\":\"/api/v1/catalogos/tipos-descuento\"}")))
    })
    public TipoDescuentoResponseDTO crearTipo(@Valid @RequestBody TipoDescuentoRequestDTO request) {
        return catalogoService.crearTipo(request);
    }

    @GetMapping("/api/v1/catalogos/tipos-descuento")
    @Operation(summary = "Listar tipos de descuento", description = "Obtiene el listado de tipos de descuento.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente"),
            @ApiResponse(responseCode = "204", description = "No hay tipos de descuento registrados", content = @Content),
            @ApiResponse(responseCode = "500", description = "Error interno del servicio",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T19:07:00\",\"status\":500,\"message\":\"Error interno del servidor\",\"path\":\"/api/v1/catalogos/tipos-descuento\"}")))
    })
    public ResponseEntity<List<TipoDescuentoResponseDTO>> listarTipos() {
        List<TipoDescuentoResponseDTO> tipos = catalogoService.listarTipos();
        if (tipos.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.ok(tipos);
    }

    @GetMapping("/internal/v1/catalogos/tipos-descuento/{id}")
    @Operation(summary = "Obtener tipo interno", description = "Retorna tipo de descuento por ID para integración interna.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tipo encontrado"),
            @ApiResponse(responseCode = "404", description = "Tipo no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servicio",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T19:07:20\",\"status\":500,\"message\":\"Error interno del servidor\",\"path\":\"/internal/v1/catalogos/tipos-descuento/1\"}")))
    })
    public TipoDescuentoResponseDTO obtenerTipoInterno(
            @Parameter(description = "ID del tipo de descuento", example = "1") @PathVariable Integer id) {
        return catalogoService.obtenerTipo(id);
    }
}
