package com.example.sistema_descuentos.usuarios_service.controller;

import com.example.sistema_descuentos.usuarios_service.dto.UsuarioElegibilidadDTO;
import com.example.sistema_descuentos.usuarios_service.dto.UsuarioRequestDTO;
import com.example.sistema_descuentos.usuarios_service.dto.UsuarioResponseDTO;
import com.example.sistema_descuentos.usuarios_service.dto.NivelRequestDTO;
import com.example.sistema_descuentos.usuarios_service.dto.NivelResponseDTO;
import com.example.sistema_descuentos.usuarios_service.exception.ApiError;
import com.example.sistema_descuentos.usuarios_service.service.UsuarioService;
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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping
@Tag(name = "Usuarios", description = "Operaciones para administrar usuarios y niveles.")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/api/v1/usuarios")
    @Operation(summary = "Registrar usuario", description = "Crea un usuario con comuna y nivel asociados.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuario creado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T18:56:00\",\"status\":400,\"message\":\"El rut es obligatorio\",\"path\":\"/api/v1/usuarios\"}"))),
            @ApiResponse(responseCode = "404", description = "Nivel o comuna no encontrados"),
            @ApiResponse(responseCode = "500", description = "Error interno del servicio",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T18:56:30\",\"status\":500,\"message\":\"Error interno del servidor\",\"path\":\"/api/v1/usuarios\"}")))
    })
    public UsuarioResponseDTO registrar(@Valid @RequestBody UsuarioRequestDTO request) {
        return usuarioService.crearUsuario(request);
    }

    @PutMapping("/api/v1/usuarios/{id}")
    @Operation(summary = "Actualizar usuario", description = "Actualiza un usuario existente por su identificador.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuario actualizado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T18:57:00\",\"status\":400,\"message\":\"El nombre es obligatorio\",\"path\":\"/api/v1/usuarios/1\"}"))),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servicio",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T18:57:20\",\"status\":500,\"message\":\"Error interno del servidor\",\"path\":\"/api/v1/usuarios/1\"}")))
    })
    public UsuarioResponseDTO actualizar(
            @Parameter(description = "ID del usuario", example = "1") @PathVariable Integer id,
            @Valid @RequestBody UsuarioRequestDTO request) {
        return usuarioService.actualizarUsuario(id, request);
    }

    @GetMapping("/api/v1/usuarios")
    @Operation(summary = "Listar usuarios", description = "Obtiene el listado de usuarios registrados.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente"),
            @ApiResponse(responseCode = "204", description = "No hay usuarios registrados", content = @Content),
            @ApiResponse(responseCode = "500", description = "Error interno del servicio",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T18:57:50\",\"status\":500,\"message\":\"Error interno del servidor\",\"path\":\"/api/v1/usuarios\"}")))
    })
    public ResponseEntity<List<UsuarioResponseDTO>> listar() {
        List<UsuarioResponseDTO> usuarios = usuarioService.listarUsuarios();
        if (usuarios.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.ok(usuarios);
    }

    @PostMapping("/api/v1/usuarios/niveles")
    @Operation(summary = "Crear nivel", description = "Crea un nuevo nivel para clasificación de usuarios.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Nivel creado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T18:58:20\",\"status\":400,\"message\":\"El nombre del nivel es obligatorio\",\"path\":\"/api/v1/usuarios/niveles\"}"))),
            @ApiResponse(responseCode = "500", description = "Error interno del servicio",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T18:58:40\",\"status\":500,\"message\":\"Error interno del servidor\",\"path\":\"/api/v1/usuarios/niveles\"}")))
    })
    public NivelResponseDTO crearNivel(@Valid @RequestBody NivelRequestDTO request) {
        return usuarioService.crearNivel(request);
    }

    @GetMapping("/api/v1/usuarios/niveles")
    @Operation(summary = "Listar niveles", description = "Obtiene el listado de niveles disponibles.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente"),
            @ApiResponse(responseCode = "204", description = "No hay niveles registrados", content = @Content),
            @ApiResponse(responseCode = "500", description = "Error interno del servicio",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T18:59:00\",\"status\":500,\"message\":\"Error interno del servidor\",\"path\":\"/api/v1/usuarios/niveles\"}")))
    })
    public ResponseEntity<List<NivelResponseDTO>> listarNiveles() {
        List<NivelResponseDTO> niveles = usuarioService.listarNiveles();
        if (niveles.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.ok(niveles);
    }

    @GetMapping("/internal/v1/usuarios/{id}")
    @Operation(summary = "Obtener usuario interno", description = "Retorna datos de usuario para consumo entre microservicios.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuario encontrado"),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servicio",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T18:59:20\",\"status\":500,\"message\":\"Error interno del servidor\",\"path\":\"/internal/v1/usuarios/1\"}")))
    })
    public UsuarioResponseDTO obtenerInterno(
            @Parameter(description = "ID del usuario", example = "1") @PathVariable Integer id) {
        return usuarioService.obtenerUsuario(id);
    }

    @GetMapping("/internal/v1/usuarios/{id}/elegibilidad")
    @Operation(summary = "Consultar elegibilidad", description = "Indica si el usuario puede aplicar a descuentos.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Elegibilidad obtenida correctamente"),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servicio",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ApiError.class),
                            examples = @ExampleObject(value = "{\"timestamp\":\"2026-06-28T18:59:40\",\"status\":500,\"message\":\"Error interno del servidor\",\"path\":\"/internal/v1/usuarios/1/elegibilidad\"}")))
    })
    public UsuarioElegibilidadDTO elegibilidad(
            @Parameter(description = "ID del usuario", example = "1") @PathVariable Integer id) {
        return usuarioService.obtenerElegibilidad(id);
    }
}
