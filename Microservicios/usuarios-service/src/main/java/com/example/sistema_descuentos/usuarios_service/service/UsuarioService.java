package com.example.sistema_descuentos.usuarios_service.service;

import com.example.sistema_descuentos.usuarios_service.dto.UsuarioElegibilidadDTO;
import com.example.sistema_descuentos.usuarios_service.dto.UsuarioRequestDTO;
import com.example.sistema_descuentos.usuarios_service.dto.UsuarioResponseDTO;
import com.example.sistema_descuentos.usuarios_service.dto.NivelRequestDTO;
import com.example.sistema_descuentos.usuarios_service.dto.NivelResponseDTO;
import com.example.sistema_descuentos.usuarios_service.model.Nivel;
import com.example.sistema_descuentos.usuarios_service.model.Usuario;
import com.example.sistema_descuentos.usuarios_service.repository.NivelRepository;
import com.example.sistema_descuentos.usuarios_service.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final NivelRepository nivelRepository;

    public UsuarioService(UsuarioRepository usuarioRepository, NivelRepository nivelRepository) {
        this.usuarioRepository = usuarioRepository;
        this.nivelRepository = nivelRepository;
    }

    public UsuarioResponseDTO crearUsuario(UsuarioRequestDTO request) {
        Nivel nivel = nivelRepository.findById(request.idNivel())
                .orElseThrow(() -> new IllegalArgumentException("Nivel no encontrado"));
        usuarioRepository.findByRut(request.rut().trim())
                .ifPresent(existing -> {
                    throw new IllegalArgumentException("Ya existe un usuario con ese RUT");
                });
        Usuario usuario = new Usuario();
        usuario.setRut(request.rut().trim());
        usuario.setNombre(request.nombre().trim());
        usuario.setComunaId(request.idComuna());
        usuario.setNivel(nivel);
        return toDto(usuarioRepository.save(usuario));
    }

    public UsuarioResponseDTO actualizarUsuario(Integer id, UsuarioRequestDTO request) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        Nivel nivel = nivelRepository.findById(request.idNivel())
                .orElseThrow(() -> new IllegalArgumentException("Nivel no encontrado"));
        usuario.setRut(request.rut().trim());
        usuario.setNombre(request.nombre().trim());
        usuario.setComunaId(request.idComuna());
        usuario.setNivel(nivel);
        return toDto(usuarioRepository.save(usuario));
    }

    public UsuarioResponseDTO obtenerUsuario(Integer id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        return toDto(usuario);
    }

    public UsuarioElegibilidadDTO obtenerElegibilidad(Integer id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        return new UsuarioElegibilidadDTO(
                usuario.getId(),
                usuario.getNivel().getId(),
                usuario.getNivel().getNombreNivel(),
                usuario.getComunaId()
        );
    }

    public List<UsuarioResponseDTO> listarUsuarios() {
        return usuarioRepository.findAll().stream().map(this::toDto).toList();
    }

    public NivelResponseDTO crearNivel(NivelRequestDTO request) {
        Nivel nivel = new Nivel();
        nivel.setNombreNivel(request.nombreNivel().trim());
        Nivel saved = nivelRepository.save(nivel);
        return new NivelResponseDTO(saved.getId(), saved.getNombreNivel());
    }

    public List<NivelResponseDTO> listarNiveles() {
        return nivelRepository.findAll().stream()
                .map(nivel -> new NivelResponseDTO(nivel.getId(), nivel.getNombreNivel()))
                .toList();
    }

    private UsuarioResponseDTO toDto(Usuario usuario) {
        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getRut(),
                usuario.getNombre(),
                usuario.getComunaId(),
                usuario.getNivel().getId(),
                usuario.getNivel().getNombreNivel()
        );
    }
}
