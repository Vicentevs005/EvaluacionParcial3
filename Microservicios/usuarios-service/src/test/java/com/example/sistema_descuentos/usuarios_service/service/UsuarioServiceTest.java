package com.example.sistema_descuentos.usuarios_service.service;

import com.example.sistema_descuentos.usuarios_service.dto.NivelRequestDTO;
import com.example.sistema_descuentos.usuarios_service.dto.UsuarioRequestDTO;
import com.example.sistema_descuentos.usuarios_service.model.Nivel;
import com.example.sistema_descuentos.usuarios_service.model.Usuario;
import com.example.sistema_descuentos.usuarios_service.repository.NivelRepository;
import com.example.sistema_descuentos.usuarios_service.repository.UsuarioRepository;
import net.datafaker.Faker;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {
    private static final Faker FAKER = new Faker(new Random(123));

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private NivelRepository nivelRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    @Test
    void crearUsuario_cuandoDatosValidos_retornaUsuarioCreado() {
        String rut = "  " + FAKER.idNumber().valid() + "  ";
        String nombre = "  " + FAKER.name().firstName() + "  ";
        String nombreNivel = FAKER.commerce().department();
        var request = new UsuarioRequestDTO(rut, nombre, 10, 1);
        Nivel nivel = buildNivel(1, nombreNivel);
        when(nivelRepository.findById(1)).thenReturn(Optional.of(nivel));
        when(usuarioRepository.findByRut(rut.trim())).thenReturn(Optional.empty());
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(invocation -> {
            Usuario usuario = invocation.getArgument(0);
            usuario.setId(5);
            return usuario;
        });

        var response = usuarioService.crearUsuario(request);

        assertEquals(5, response.id());
        assertEquals(rut.trim(), response.rut());
        assertEquals(nombre.trim(), response.nombre());
        assertEquals(10, response.idComuna());
        assertEquals(1, response.idNivel());
        assertEquals(nombreNivel, response.nombreNivel());

        ArgumentCaptor<Usuario> captor = ArgumentCaptor.forClass(Usuario.class);
        verify(usuarioRepository).save(captor.capture());
        assertEquals(rut.trim(), captor.getValue().getRut());
    }

    @Test
    void crearUsuario_cuandoNivelNoExiste_lanzaExcepcion() {
        var request = new UsuarioRequestDTO(FAKER.idNumber().valid(), FAKER.name().firstName(), 10, 99);
        when(nivelRepository.findById(99)).thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> usuarioService.crearUsuario(request)
        );
        assertEquals("Nivel no encontrado", ex.getMessage());
    }

    @Test
    void crearUsuario_cuandoRutDuplicado_lanzaExcepcion() {
        String rut = FAKER.idNumber().valid();
        var request = new UsuarioRequestDTO(rut, FAKER.name().firstName(), 10, 1);
        when(nivelRepository.findById(1)).thenReturn(Optional.of(buildNivel(1, FAKER.commerce().department())));
        when(usuarioRepository.findByRut(rut)).thenReturn(Optional.of(new Usuario()));

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> usuarioService.crearUsuario(request)
        );
        assertEquals("Ya existe un usuario con ese RUT", ex.getMessage());
    }

    @Test
    void actualizarUsuario_cuandoExiste_retornaUsuarioActualizado() {
        String rutActual = FAKER.idNumber().valid();
        String rutNuevo = FAKER.idNumber().valid();
        String nombreNuevo = FAKER.name().firstName();
        String nivelNuevoNombre = FAKER.commerce().department();
        Usuario usuario = buildUsuario(3, rutActual, FAKER.name().firstName(), 5, buildNivel(1, FAKER.commerce().department()));
        var request = new UsuarioRequestDTO(rutNuevo, nombreNuevo, 8, 2);
        Nivel nuevoNivel = buildNivel(2, nivelNuevoNombre);
        when(usuarioRepository.findById(3)).thenReturn(Optional.of(usuario));
        when(nivelRepository.findById(2)).thenReturn(Optional.of(nuevoNivel));
        when(usuarioRepository.save(usuario)).thenReturn(usuario);

        var response = usuarioService.actualizarUsuario(3, request);

        assertEquals(rutNuevo, response.rut());
        assertEquals(nombreNuevo, response.nombre());
        assertEquals(8, response.idComuna());
        assertEquals(2, response.idNivel());
        assertEquals(nivelNuevoNombre, response.nombreNivel());
    }

    @Test
    void actualizarUsuario_cuandoNoExiste_lanzaExcepcion() {
        when(usuarioRepository.findById(99)).thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> usuarioService.actualizarUsuario(99, new UsuarioRequestDTO("1", "X", 1, 1))
        );
        assertEquals("Usuario no encontrado", ex.getMessage());
    }

    @Test
    void obtenerUsuario_cuandoExiste_retornaDto() {
        String nombre = FAKER.name().firstName();
        Usuario usuario = buildUsuario(1, FAKER.idNumber().valid(), nombre, 3, buildNivel(1, FAKER.commerce().department()));
        when(usuarioRepository.findById(1)).thenReturn(Optional.of(usuario));

        var response = usuarioService.obtenerUsuario(1);

        assertEquals(1, response.id());
        assertEquals(nombre, response.nombre());
    }

    @Test
    void obtenerUsuario_cuandoNoExiste_lanzaExcepcion() {
        when(usuarioRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> usuarioService.obtenerUsuario(1));
    }

    @Test
    void obtenerElegibilidad_cuandoExiste_retornaDatosDeElegibilidad() {
        String nivelNombre = FAKER.commerce().department();
        Usuario usuario = buildUsuario(4, FAKER.idNumber().valid(), FAKER.name().firstName(), 7, buildNivel(2, nivelNombre));
        when(usuarioRepository.findById(4)).thenReturn(Optional.of(usuario));

        var response = usuarioService.obtenerElegibilidad(4);

        assertEquals(4, response.idUsuario());
        assertEquals(2, response.idNivel());
        assertEquals(nivelNombre, response.nivel());
        assertEquals(7, response.idComuna());
    }

    @Test
    void listarUsuarios_retornaListaMapeada() {
        String nombre = FAKER.name().firstName();
        when(usuarioRepository.findAll()).thenReturn(List.of(
                buildUsuario(1, FAKER.idNumber().valid(), nombre, 1, buildNivel(1, FAKER.commerce().department()))
        ));

        var response = usuarioService.listarUsuarios();

        assertEquals(1, response.size());
        assertEquals(nombre, response.getFirst().nombre());
    }

    @Test
    void crearNivel_cuandoDatosValidos_retornaNivelCreado() {
        String nivelNombre = "  " + FAKER.commerce().department() + "  ";
        when(nivelRepository.save(any(Nivel.class))).thenAnswer(invocation -> {
            Nivel nivel = invocation.getArgument(0);
            nivel.setId(10);
            return nivel;
        });

        var response = usuarioService.crearNivel(new NivelRequestDTO(nivelNombre));

        assertEquals(10, response.id());
        assertEquals(nivelNombre.trim(), response.nombreNivel());
    }

    @Test
    void listarNiveles_retornaListaMapeada() {
        String nivelNombre = FAKER.commerce().department();
        when(nivelRepository.findAll()).thenReturn(List.of(buildNivel(1, nivelNombre)));

        var response = usuarioService.listarNiveles();

        assertEquals(1, response.size());
        assertEquals(nivelNombre, response.getFirst().nombreNivel());
    }

    private Nivel buildNivel(Integer id, String nombre) {
        Nivel nivel = new Nivel();
        nivel.setId(id);
        nivel.setNombreNivel(nombre);
        return nivel;
    }

    private Usuario buildUsuario(Integer id, String rut, String nombre, Integer comunaId, Nivel nivel) {
        Usuario usuario = new Usuario();
        usuario.setId(id);
        usuario.setRut(rut);
        usuario.setNombre(nombre);
        usuario.setComunaId(comunaId);
        usuario.setNivel(nivel);
        return usuario;
    }
}
