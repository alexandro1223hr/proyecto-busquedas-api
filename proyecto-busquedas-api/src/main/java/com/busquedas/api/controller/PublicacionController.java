package com.busquedas.api.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.busquedas.api.dto.PublicacionDTO;
import com.busquedas.api.entity.Publicacion;
import com.busquedas.api.service.PublicacionService;

@RestController
@RequestMapping("/api/publicaciones")
public class PublicacionController {

    private final PublicacionService service;

    public PublicacionController(PublicacionService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Publicacion>> listarTodas() {

        return ResponseEntity.ok(service.listarTodas());
    }

    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<List<Publicacion>> listarPorUsuario(@PathVariable UUID idUsuario) {

        return ResponseEntity.ok(service.listarPorUsuario(idUsuario));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Publicacion> obtenerPorId(@PathVariable UUID id) {

        Publicacion publicacion = service.obtenerPorId(id);

        if (publicacion == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(publicacion);
    }

    @PostMapping
    public ResponseEntity<Publicacion> crear(@RequestBody PublicacionDTO publicacion) {

        Publicacion nuevaPublicacion = service.guardar(publicacion);

        return ResponseEntity.ok(nuevaPublicacion);
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<Publicacion> cambiarEstado(@PathVariable UUID id, @RequestParam String estado) {

        Publicacion publicacion = service.cambiarEstado(id, estado);
        if (publicacion == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(publicacion);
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