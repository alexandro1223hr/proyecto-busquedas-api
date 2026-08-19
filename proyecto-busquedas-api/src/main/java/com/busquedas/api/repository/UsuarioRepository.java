package com.busquedas.api.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.busquedas.api.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, UUID> {

    List<Usuario> findByEliminadoFalse();
    Optional<Usuario> findByCorreoAndEliminadoFalse(String correo);

}