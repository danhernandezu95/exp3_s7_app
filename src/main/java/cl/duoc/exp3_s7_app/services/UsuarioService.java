package cl.duoc.exp3_s7_app.services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import cl.duoc.exp3_s7_app.dto.UsuarioRequest;
import cl.duoc.exp3_s7_app.dto.UsuarioResponse;
import cl.duoc.exp3_s7_app.model.UsuarioEntity;
import cl.duoc.exp3_s7_app.repository.UsuarioRepository;

@Service
public class UsuarioService {
    final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    UsuarioResponse toDTO(UsuarioEntity usuario) {
        return new UsuarioResponse(usuario.getId(), usuario.getNombre(), usuario.getEmail());
    }

    public List<UsuarioResponse> GetAll() {
        return usuarioRepository.findAll().stream().map(this::toDTO).toList();
    }

    public UsuarioResponse GetByID(Long id) {
        Optional<UsuarioEntity> usuario = usuarioRepository.findById(id);
        return usuario.map(this::toDTO).orElse(null);
    }

    public List<UsuarioResponse> GetAllActives() {
        return usuarioRepository.getUsuariosActivos().stream().map(this::toDTO).toList();
    }

    public UsuarioResponse createUsuario(UsuarioRequest nuevo) {
        UsuarioEntity usuario = new UsuarioEntity();
        usuario.setNombre(nuevo.getNombre());
        usuario.setEmail(nuevo.getEmail());
        usuario.setActivo(true);
        usuario.setCreacion(LocalDateTime.now());

        UsuarioEntity saved = usuarioRepository.saveAndFlush(usuario);
        return toDTO(saved);
    }

    public UsuarioResponse updateUsuario(Long id, UsuarioRequest nuevo) {
        Optional<UsuarioEntity> optional = usuarioRepository.findById(id);

        if (optional.isEmpty()) return null;

        UsuarioEntity usuario = optional.get();
        usuario.setNombre((nuevo.getNombre()));
        usuario.setEmail(nuevo.getEmail());

        UsuarioEntity saved = usuarioRepository.saveAndFlush(usuario);
        return toDTO(saved);
    }

    public Boolean deleteUsuario(Long id) {
        if(usuarioRepository.existsById(id)) {
            usuarioRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Boolean disableUsuario(Long id) {
        Optional<UsuarioEntity> optional = usuarioRepository.findById(id);

        if(optional.isEmpty()) return false;

        UsuarioEntity usuario = optional.get();
        usuario.setActivo(false);
        usuarioRepository.saveAndFlush(usuario);

        return true;
    }

}
