package cl.duoc.exp3_s7_app.controller;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.duoc.exp3_s7_app.dto.UsuarioRequest;
import cl.duoc.exp3_s7_app.dto.UsuarioResponse;
import cl.duoc.exp3_s7_app.services.UsuarioService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    
    final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponse>> getAll() {
        List<UsuarioResponse> usuarios = usuarioService.GetAll();
        usuarios.forEach(this::agregarLinks);
        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getByID(@PathVariable Long id) {
        UsuarioResponse usuario = usuarioService.GetByID(id);

        if(usuario == null) return ResponseEntity.notFound().build();

        agregarLinks(usuario);
        return ResponseEntity.ok(usuario);
    }

    @GetMapping("/activos")
    public ResponseEntity<List<UsuarioResponse>> getAllActives() {
        List<UsuarioResponse> usuarios = usuarioService.GetAllActives();
        usuarios.forEach(this::agregarLinks);
        return ResponseEntity.ok(usuarios);
    }

    @PostMapping
    public ResponseEntity<UsuarioResponse> createUsuario(@Valid @RequestBody UsuarioRequest nuevo) {
        UsuarioResponse usuario = usuarioService.createUsuario(nuevo);
        agregarLinks(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(usuario);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUsuario(@PathVariable Long id, @Valid @RequestBody UsuarioRequest nuevo) {
        UsuarioResponse updated = usuarioService.updateUsuario(id, nuevo);

        if(updated == null) return ResponseEntity.notFound().build();

        agregarLinks(updated);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUsuario(@PathVariable Long id) {
        Boolean deleted = usuarioService.deleteUsuario(id);

        if(!deleted) return ResponseEntity.notFound().build();

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/desactivar")
    public ResponseEntity<?> disableUsuario(@PathVariable Long id) {
        Boolean disabled = usuarioService.deleteUsuario(id);

        if(!disabled) ResponseEntity.notFound().build();

        return ResponseEntity.noContent().build();
    }

    void agregarLinks(UsuarioResponse usuario) {
        usuario.add(linkTo(methodOn(UsuarioController.class).getByID(usuario.getId())).withSelfRel());
        usuario.add(linkTo(methodOn(UsuarioController.class).getAll()).withRel("usuarios"));
        usuario.add(linkTo(methodOn(UsuarioController.class).updateUsuario(usuario.getId(), null)).withRel("update"));
        usuario.add(linkTo(methodOn(UsuarioController.class).deleteUsuario(usuario.getId())).withRel("delete"));
        usuario.add(linkTo(methodOn(UsuarioController.class).disableUsuario(usuario.getId())).withRel("disable"));
    }

}
