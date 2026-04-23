package cl.duoc.exp3_s7_app.services;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import cl.duoc.exp3_s7_app.dto.UsuarioRequest;
import cl.duoc.exp3_s7_app.dto.UsuarioResponse;
import cl.duoc.exp3_s7_app.model.UsuarioEntity;
import cl.duoc.exp3_s7_app.repository.UsuarioRepository;

@ExtendWith(MockitoExtension.class)
public class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    private UsuarioEntity usuarioEntity;

    @BeforeEach
    void setUp() {
        usuarioEntity = new UsuarioEntity();
        usuarioEntity.setId(1L);
        usuarioEntity.setNombre("Juan Perez");
        usuarioEntity.setEmail("juan@example.com");
        usuarioEntity.setActivo(true);
    }

    @Test
    void testGetAll() {
        // Arrange
        when(usuarioRepository.findAll()).thenReturn(Arrays.asList(usuarioEntity));

        // Act
        List<UsuarioResponse> result = usuarioService.GetAll();

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Juan Perez", result.get(0).getNombre());
        verify(usuarioRepository, times(1)).findAll();
    }

    @Test
    void testGetAllActives() {
        // Arrange
        when(usuarioRepository.getUsuariosActivos()).thenReturn(Arrays.asList(usuarioEntity));

        // Act
        List<UsuarioResponse> result = usuarioService.GetAllActives();

        // Assert
        assertNotNull(result);
        assertFalse(result.isEmpty());
        verify(usuarioRepository, times(1)).getUsuariosActivos();
    }

    @Test
    void testCreateUsuario() {
        // Arrange
        UsuarioRequest request = new UsuarioRequest(Long.valueOf(0), "Juan Perez", "juan@example.com");
        when(usuarioRepository.saveAndFlush(any(UsuarioEntity.class))).thenReturn(usuarioEntity);

        // Act
        UsuarioResponse result = usuarioService.createUsuario(request);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Juan Perez", result.getNombre());
        verify(usuarioRepository, times(1)).saveAndFlush(any(UsuarioEntity.class));
    }

    @Test
    void testDeleteUsuarioSuccess() {
        // Arrange
        when(usuarioRepository.existsById(1L)).thenReturn(true);

        // Act
        Boolean result = usuarioService.deleteUsuario(1L);

        // Assert
        assertTrue(result);
        verify(usuarioRepository, times(1)).deleteById(1L);
    }

    @Test
    void testGetByIDNotFound() {
        // Arrange
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        // Act
        UsuarioResponse result = usuarioService.GetByID(99L);

        // Assert
        assertNull(result);
    }
}
