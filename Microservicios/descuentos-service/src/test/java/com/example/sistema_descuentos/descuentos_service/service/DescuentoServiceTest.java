package com.example.sistema_descuentos.descuentos_service.service;

import com.example.sistema_descuentos.descuentos_service.client.CatalogosClient;
import com.example.sistema_descuentos.descuentos_service.client.UbicacionesClient;
import com.example.sistema_descuentos.descuentos_service.client.UsuariosClient;
import com.example.sistema_descuentos.descuentos_service.client.dto.UsuarioElegibilidadClientDTO;
import com.example.sistema_descuentos.descuentos_service.dto.AplicarDescuentoDTO;
import com.example.sistema_descuentos.descuentos_service.dto.DescuentoRequestDTO;
import com.example.sistema_descuentos.descuentos_service.model.Descuento;
import com.example.sistema_descuentos.descuentos_service.model.UsuarioDescuento;
import com.example.sistema_descuentos.descuentos_service.repository.DescuentoRepository;
import com.example.sistema_descuentos.descuentos_service.repository.UsuarioDescuentoRepository;
import net.datafaker.Faker;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DescuentoServiceTest {
    private static final Faker FAKER = new Faker(new Random(123));

    @Mock
    private DescuentoRepository descuentoRepository;

    @Mock
    private UsuarioDescuentoRepository usuarioDescuentoRepository;

    @Mock
    private UsuariosClient usuariosClient;

    @Mock
    private CatalogosClient catalogosClient;

    @Mock
    private UbicacionesClient ubicacionesClient;

    @InjectMocks
    private DescuentoService descuentoService;

    @Test
    void crearDescuento_cuandoReferenciasValidas_retornaDescuentoCreado() {
        String descripcion = "  " + FAKER.commerce().promotionCode() + "  ";
        var request = new DescuentoRequestDTO(15.0, descripcion, 1, 2, 3);
        when(descuentoRepository.save(any(Descuento.class))).thenAnswer(invocation -> {
            Descuento descuento = invocation.getArgument(0);
            descuento.setId(100);
            return descuento;
        });

        var response = descuentoService.crearDescuento(request);

        verify(catalogosClient).obtenerFranquicia(1);
        verify(catalogosClient).obtenerTipoDescuento(2);
        verify(ubicacionesClient).obtenerComuna(3);
        assertEquals(100, response.id());
        assertEquals(descripcion.trim(), response.descripcion());
        assertEquals(15.0, response.valorDescuento());
        assertEquals(1, response.idFranquicia());
        assertEquals(2, response.idTipoDescuento());
        assertEquals(3, response.idComuna());
    }

    @Test
    void listarDescuentos_retornaListaMapeada() {
        String descripcion = FAKER.commerce().productName();
        when(descuentoRepository.findAll()).thenReturn(List.of(buildDescuento(1, 10.0, descripcion, 1, 2, 5)));

        var response = descuentoService.listarDescuentos();

        assertEquals(1, response.size());
        assertEquals(descripcion, response.getFirst().descripcion());
    }

    @Test
    void obtenerDescuento_cuandoExiste_retornaDto() {
        String descripcion = FAKER.commerce().productName();
        when(descuentoRepository.findById(7)).thenReturn(Optional.of(buildDescuento(7, 20.0, descripcion, 2, 3, 4)));

        var response = descuentoService.obtenerDescuento(7);

        assertEquals(7, response.id());
        assertEquals(20.0, response.valorDescuento());
        assertEquals(descripcion, response.descripcion());
    }

    @Test
    void obtenerDescuento_cuandoNoExiste_lanzaExcepcion() {
        when(descuentoRepository.findById(99)).thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> descuentoService.obtenerDescuento(99)
        );
        assertEquals("Descuento no encontrado", ex.getMessage());
    }

    @Test
    void aplicarDescuento_cuandoComunaCoincide_aplicaDescuentoCorrectamente() {
        var request = new AplicarDescuentoDTO(10, 5);
        Descuento descuento = buildDescuento(5, 10.0, FAKER.commerce().promotionCode(), 1, 1, 3);
        when(usuariosClient.obtenerElegibilidad(10))
                .thenReturn(new UsuarioElegibilidadClientDTO(10, 1, "Gold", 3));
        when(descuentoRepository.findById(5)).thenReturn(Optional.of(descuento));
        when(usuarioDescuentoRepository.save(any(UsuarioDescuento.class))).thenAnswer(invocation -> {
            UsuarioDescuento registro = invocation.getArgument(0);
            registro.setDescuento(descuento);
            registro.setFechaAplicacion(LocalDateTime.of(2025, 6, 1, 12, 0));
            return registro;
        });

        var response = descuentoService.aplicarDescuento(request);

        assertEquals(10, response.idUsuario());
        assertEquals(5, response.idDescuento());
        assertNotNull(response.fechaAplicacion());
        assertEquals("Descuento aplicado correctamente", response.mensaje());
    }

    @Test
    void aplicarDescuento_cuandoComunaNoCoincide_lanzaExcepcion() {
        var request = new AplicarDescuentoDTO(10, 5);
        when(usuariosClient.obtenerElegibilidad(10))
                .thenReturn(new UsuarioElegibilidadClientDTO(10, 1, "Gold", 1));
        when(descuentoRepository.findById(5))
                .thenReturn(Optional.of(buildDescuento(5, 10.0, FAKER.commerce().promotionCode(), 1, 1, 3)));

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> descuentoService.aplicarDescuento(request)
        );
        assertEquals("El descuento no aplica para la comuna del usuario", ex.getMessage());
    }

    @Test
    void aplicarDescuento_cuandoDescuentoNoExiste_lanzaExcepcion() {
        when(usuariosClient.obtenerElegibilidad(10))
                .thenReturn(new UsuarioElegibilidadClientDTO(10, 1, "Gold", 3));
        when(descuentoRepository.findById(99)).thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> descuentoService.aplicarDescuento(new AplicarDescuentoDTO(10, 99))
        );
        assertEquals("Descuento no encontrado", ex.getMessage());
    }

    @Test
    void historialUsuario_retornaHistorialMapeado() {
        Descuento descuento = buildDescuento(2, 5.0, FAKER.commerce().promotionCode(), 1, 1, 1);
        UsuarioDescuento registro = new UsuarioDescuento();
        registro.setUsuarioId(15);
        registro.setDescuento(descuento);
        registro.setFechaAplicacion(LocalDateTime.of(2025, 5, 10, 9, 30));
        when(usuarioDescuentoRepository.findByUsuarioId(15)).thenReturn(List.of(registro));

        var response = descuentoService.historialUsuario(15);

        assertEquals(1, response.size());
        assertEquals(15, response.getFirst().idUsuario());
        assertEquals(2, response.getFirst().idDescuento());
    }

    private Descuento buildDescuento(Integer id, Double valor, String descripcion, Integer franquiciaId,
                                     Integer tipoId, Integer comunaId) {
        Descuento descuento = new Descuento();
        descuento.setId(id);
        descuento.setValorDescuento(valor);
        descuento.setDescripcion(descripcion);
        descuento.setFranquiciaId(franquiciaId);
        descuento.setTipoDescuentoId(tipoId);
        descuento.setComunaId(comunaId);
        return descuento;
    }
}
