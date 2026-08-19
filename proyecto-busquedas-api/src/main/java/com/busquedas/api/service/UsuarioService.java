package com.busquedas.api.service;

import java.util.List;
import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.busquedas.api.dto.ActualizarUsuarioDTO;
import com.busquedas.api.dto.CrearUsuarioDTO;
import com.busquedas.api.entity.Usuario;
import com.busquedas.api.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Usuario> listarTodos() {
        return repository.findByEliminadoFalse();
    }

    public Usuario obtenerPorId(UUID id) {
        Usuario usuario = repository.findById(id).orElse(null);

        if (usuario == null || Boolean.TRUE.equals(usuario.getEliminado())) {
            return null;
        }

        return usuario;
    }

    public Usuario guardar(CrearUsuarioDTO dto) {
        Usuario usuario = new Usuario();
        usuario.setNombre(dto.getNombre());
        usuario.setCorreo(dto.getCorreo());
        usuario.setTelefono(dto.getTelefono());
        usuario.setEliminado(false);

        if (dto.getPassword() != null) {
            usuario.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        return repository.save(usuario);
    }

    public Usuario actualizarPerfil(UUID id, ActualizarUsuarioDTO dto) {
        Usuario usuario = obtenerPorId(id);
        if (usuario == null) {
            throw new RuntimeException("Usuario no encontrado");
        }

        usuario.setCorreo(dto.getCorreo());
        usuario.setTelefono(dto.getTelefono());

        return repository.save(usuario);
    }


    public boolean eliminar(UUID id) {
        Usuario usuario = repository.findById(id).orElse(null);

        if (usuario == null) {
            return false;
        }

        usuario.setEliminado(true);
        repository.save(usuario);

        return true;
    }
}