package com.busquedas.api.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.busquedas.api.entity.Publicacion;

public interface PublicacionRepository extends JpaRepository<Publicacion, UUID> {

	List<Publicacion> findByEliminadoFalse();
	List<Publicacion> findByUsuarioIdAndEliminadoFalse(UUID idUsuario);
}
