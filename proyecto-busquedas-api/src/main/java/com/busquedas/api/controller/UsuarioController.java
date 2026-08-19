package com.busquedas.api.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.busquedas.api.dto.ActualizarUsuarioDTO;
import com.busquedas.api.dto.CrearUsuarioDTO;
import com.busquedas.api.entity.Usuario;
import com.busquedas.api.service.UsuarioService;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Usuario>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtenerPorId(@PathVariable UUID id) {
        Usuario usuario = service.obtenerPorId(id);

        if (usuario == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(usuario);
    }

    @PostMapping
    public ResponseEntity<Usuario> crear(@RequestBody CrearUsuarioDTO usuario) {
        Usuario nuevoUsuario = service.guardar(usuario);
        return ResponseEntity.ok(nuevoUsuario);
    }

    @PutMapping("/{id}/perfil")
    public ResponseEntity<Usuario> actualizarPerfil(@PathVariable UUID id, @RequestBody ActualizarUsuarioDTO dto) {
        return ResponseEntity.ok(service.actualizarPerfil(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        boolean eliminado = service.eliminar(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}