package com.busquedas.api.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.busquedas.api.dto.PublicacionDTO;
import com.busquedas.api.entity.Publicacion;
import com.busquedas.api.repository.PublicacionRepository;
import com.busquedas.api.repository.UsuarioRepository;

@Service
public class PublicacionService {

    private final PublicacionRepository repository;
    private final UsuarioRepository usuarioRepository;

    public PublicacionService(
            PublicacionRepository repository,
            UsuarioRepository usuarioRepository) {

        this.repository = repository;
        this.usuarioRepository = usuarioRepository;
    }

    public List<Publicacion> listarTodas() {
        return repository.findByEliminadoFalse();
    }

    public List<Publicacion> listarPorUsuario(UUID idUsuario) {
        return repository.findByUsuarioIdAndEliminadoFalse(idUsuario);
    }

    public Publicacion obtenerPorId(UUID id) {

        Publicacion publicacion =
                repository.findById(id).orElse(null);

        if (publicacion == null ||
            Boolean.TRUE.equals(publicacion.getEliminado())) {

            return null;
        }

        return publicacion;
    }

    public Publicacion guardar(PublicacionDTO dto) {

        if (dto.getIdUsuario() == null) {
            throw new IllegalArgumentException(
                "La publicación debe tener un usuario"
            );
        }

        var usuario = usuarioRepository.findById(dto.getIdUsuario())
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "El usuario no existe"
                    )
                );

        Publicacion publicacion = Publicacion.builder()
                .usuario(usuario)
                .nombreUsuario(dto.getNombreUsuario())
                .telefonoUsuario(dto.getTelefonoUsuario())
                .telefonoOpcional(dto.getTelefonoOpcional())
                .nombreMascota(dto.getNombreMascota())
                .caracteristicaMascota1(dto.getCaracteristicaMascota1())
                .caracteristicaMascota2(dto.getCaracteristicaMascota2())
                .caracteristicaMascota3(dto.getCaracteristicaMascota3())
                .descripcionFechaHoraPerdido(dto.getDescripcionFechaHoraPerdido())
                .ubicacionPerdido(dto.getUbicacionPerdido())
                .ciudadDistrito(dto.getCiudadDistrito())
                .latitud(dto.getLatitud())
                .longitud(dto.getLongitud())
                .monto(dto.getMonto())
                .estadoBusqueda(dto.getEstadoBusqueda() != null ? dto.getEstadoBusqueda() : "Buscando")
                .fotoUrl(dto.getFotoUrl())
                .fechaHoraPublicacion(LocalDateTime.now())
                .fechaHoraActualizacion(LocalDateTime.now())
                .eliminado(false)
                .build();

        return repository.save(publicacion);
    }

    public Publicacion cambiarEstado(UUID id, String nuevoEstado) {
        Publicacion publicacion = obtenerPorId(id);
        if (publicacion == null) {
            return null;
        }

        publicacion.setEstadoBusqueda(nuevoEstado);
        publicacion.setFechaHoraActualizacion(LocalDateTime.now());
        return repository.save(publicacion);
    }

    public boolean eliminar(UUID id) {

        Publicacion publicacion =
                repository.findById(id).orElse(null);

        if (publicacion == null) {
            return false;
        }

        publicacion.setEliminado(true);

        publicacion.setFechaHoraActualizacion(
            LocalDateTime.now()
        );

        repository.save(publicacion);

        return true;
    }
}