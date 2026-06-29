package com.example.sistema_descuentos.descuentos_service.service;

import com.example.sistema_descuentos.descuentos_service.client.CatalogosClient;
import com.example.sistema_descuentos.descuentos_service.client.UbicacionesClient;
import com.example.sistema_descuentos.descuentos_service.client.UsuariosClient;
import com.example.sistema_descuentos.descuentos_service.dto.AplicacionDescuentoResponseDTO;
import com.example.sistema_descuentos.descuentos_service.dto.AplicarDescuentoDTO;
import com.example.sistema_descuentos.descuentos_service.dto.DescuentoRequestDTO;
import com.example.sistema_descuentos.descuentos_service.dto.DescuentoResponseDTO;
import com.example.sistema_descuentos.descuentos_service.dto.HistorialDescuentoDTO;
import com.example.sistema_descuentos.descuentos_service.model.Descuento;
import com.example.sistema_descuentos.descuentos_service.model.UsuarioDescuento;
import com.example.sistema_descuentos.descuentos_service.repository.DescuentoRepository;
import com.example.sistema_descuentos.descuentos_service.repository.UsuarioDescuentoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DescuentoService {

    private final DescuentoRepository descuentoRepository;
    private final UsuarioDescuentoRepository usuarioDescuentoRepository;
    private final UsuariosClient usuariosClient;
    private final CatalogosClient catalogosClient;
    private final UbicacionesClient ubicacionesClient;

    public DescuentoService(
            DescuentoRepository descuentoRepository,
            UsuarioDescuentoRepository usuarioDescuentoRepository,
            UsuariosClient usuariosClient,
            CatalogosClient catalogosClient,
            UbicacionesClient ubicacionesClient
    ) {
        this.descuentoRepository = descuentoRepository;
        this.usuarioDescuentoRepository = usuarioDescuentoRepository;
        this.usuariosClient = usuariosClient;
        this.catalogosClient = catalogosClient;
        this.ubicacionesClient = ubicacionesClient;
    }

    public DescuentoResponseDTO crearDescuento(DescuentoRequestDTO request) {
        catalogosClient.obtenerFranquicia(request.idFranquicia());
        catalogosClient.obtenerTipoDescuento(request.idTipoDescuento());
        ubicacionesClient.obtenerComuna(request.idComuna());

        Descuento descuento = new Descuento();
        descuento.setValorDescuento(request.valorDescuento());
        descuento.setDescripcion(request.descripcion().trim());
        descuento.setFranquiciaId(request.idFranquicia());
        descuento.setTipoDescuentoId(request.idTipoDescuento());
        descuento.setComunaId(request.idComuna());
        return toDto(descuentoRepository.save(descuento));
    }

    public List<DescuentoResponseDTO> listarDescuentos() {
        return descuentoRepository.findAll().stream().map(this::toDto).toList();
    }

    public DescuentoResponseDTO obtenerDescuento(Integer id) {
        Descuento descuento = descuentoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Descuento no encontrado"));
        return toDto(descuento);
    }

    public AplicacionDescuentoResponseDTO aplicarDescuento(AplicarDescuentoDTO request) {
        var usuario = usuariosClient.obtenerElegibilidad(request.idUsuario());
        Descuento descuento = descuentoRepository.findById(request.idDescuento())
                .orElseThrow(() -> new IllegalArgumentException("Descuento no encontrado"));

        if (!descuento.getComunaId().equals(usuario.idComuna())) {
            throw new IllegalArgumentException("El descuento no aplica para la comuna del usuario");
        }

        UsuarioDescuento usuarioDescuento = new UsuarioDescuento();
        usuarioDescuento.setUsuarioId(request.idUsuario());
        usuarioDescuento.setDescuento(descuento);
        usuarioDescuento.setFechaAplicacion(LocalDateTime.now());
        UsuarioDescuento saved = usuarioDescuentoRepository.save(usuarioDescuento);

        return new AplicacionDescuentoResponseDTO(
                saved.getUsuarioId(),
                saved.getDescuento().getId(),
                saved.getFechaAplicacion(),
                "Descuento aplicado correctamente"
        );
    }

    public List<HistorialDescuentoDTO> historialUsuario(Integer idUsuario) {
        return usuarioDescuentoRepository.findByUsuarioId(idUsuario).stream()
                .map(item -> new HistorialDescuentoDTO(item.getUsuarioId(), item.getDescuento().getId(), item.getFechaAplicacion()))
                .toList();
    }

    private DescuentoResponseDTO toDto(Descuento descuento) {
        return new DescuentoResponseDTO(
                descuento.getId(),
                descuento.getDescripcion(),
                descuento.getValorDescuento(),
                descuento.getFranquiciaId(),
                descuento.getTipoDescuentoId(),
                descuento.getComunaId()
        );
    }
}
