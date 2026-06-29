package com.example.sistema_descuentos.descuentos_service.controller;

import com.example.sistema_descuentos.descuentos_service.dto.AplicacionDescuentoResponseDTO;
import com.example.sistema_descuentos.descuentos_service.dto.AplicarDescuentoDTO;
import com.example.sistema_descuentos.descuentos_service.dto.DescuentoRequestDTO;
import com.example.sistema_descuentos.descuentos_service.dto.DescuentoResponseDTO;
import com.example.sistema_descuentos.descuentos_service.dto.HistorialDescuentoDTO;
import com.example.sistema_descuentos.descuentos_service.exception.ApiError;
import com.example.sistema_descuentos.descuentos_service.service.DescuentoService;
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
@Tag(name = "Descuentos", description = "Operaciones para crear, consultar y aplicar descuentos.")
public class DescuentoController {

    private final DescuentoService descuentoService;

    public DescuentoController(DescuentoService descuentoService) {
        this.descuentoService = descuentoService;
    }

    @PostMapping("/api/v1/descuentos")
    @Operation(summary = "Crear descuento", description = "Registra un descuento con referencias a franquicia, tipo y comuna.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Descuento creado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T19:00:00\",\"status\":400,\"message\":\"El valor del descuento es obligatorio\",\"path\":\"/api/v1/descuentos\"}"))),
            @ApiResponse(responseCode = "404", description = "Entidad relacionada no encontrada"),
            @ApiResponse(responseCode = "500", description = "Error interno del servicio",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T19:00:20\",\"status\":500,\"message\":\"Error interno del servidor\",\"path\":\"/api/v1/descuentos\"}")))
    })
    public DescuentoResponseDTO crearDescuento(@Valid @RequestBody DescuentoRequestDTO request) {
        return descuentoService.crearDescuento(request);
    }

    @GetMapping("/api/v1/descuentos")
    @Operation(summary = "Listar descuentos", description = "Obtiene todos los descuentos vigentes registrados.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente"),
            @ApiResponse(responseCode = "204", description = "No hay descuentos registrados", content = @Content),
            @ApiResponse(responseCode = "500", description = "Error interno del servicio",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T19:00:40\",\"status\":500,\"message\":\"Error interno del servidor\",\"path\":\"/api/v1/descuentos\"}")))
    })
    public ResponseEntity<List<DescuentoResponseDTO>> listarDescuentos() {
        List<DescuentoResponseDTO> descuentos = descuentoService.listarDescuentos();
        if (descuentos.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.ok(descuentos);
    }

    @GetMapping("/internal/v1/descuentos/{id}")
    @Operation(summary = "Obtener descuento interno", description = "Entrega descuento por ID para consumo interno.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Descuento encontrado"),
            @ApiResponse(responseCode = "404", description = "Descuento no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servicio",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T19:01:00\",\"status\":500,\"message\":\"Error interno del servidor\",\"path\":\"/internal/v1/descuentos/1\"}")))
    })
    public DescuentoResponseDTO obtenerDescuentoInterno(
            @Parameter(description = "ID del descuento", example = "1") @PathVariable Integer id) {
        return descuentoService.obtenerDescuento(id);
    }

    @PostMapping("/internal/v1/descuentos/aplicar")
    @Operation(summary = "Aplicar descuento", description = "Aplica un descuento a un usuario y registra el historial.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Descuento aplicado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o no elegibles",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T19:01:20\",\"status\":400,\"message\":\"El usuario no es elegible para descuentos\",\"path\":\"/internal/v1/descuentos/aplicar\"}"))),
            @ApiResponse(responseCode = "404", description = "Usuario o descuento no encontrados"),
            @ApiResponse(responseCode = "500", description = "Error interno del servicio",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T19:01:40\",\"status\":500,\"message\":\"Error interno del servidor\",\"path\":\"/internal/v1/descuentos/aplicar\"}")))
    })
    public AplicacionDescuentoResponseDTO aplicar(@Valid @RequestBody AplicarDescuentoDTO dto) {
        return descuentoService.aplicarDescuento(dto);
    }

    @GetMapping("/internal/v1/descuentos/historial/usuario/{idUsuario}")
    @Operation(summary = "Historial por usuario", description = "Obtiene el historial de descuentos aplicados a un usuario.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Historial obtenido correctamente"),
            @ApiResponse(responseCode = "204", description = "El usuario no tiene historial de descuentos", content = @Content),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servicio",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T19:02:00\",\"status\":500,\"message\":\"Error interno del servidor\",\"path\":\"/internal/v1/descuentos/historial/usuario/1\"}")))
    })
    public ResponseEntity<List<HistorialDescuentoDTO>> historial(
            @Parameter(description = "ID del usuario", example = "1") @PathVariable Integer idUsuario) {
        List<HistorialDescuentoDTO> historial = descuentoService.historialUsuario(idUsuario);
        if (historial.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.ok(historial);
    }
}
