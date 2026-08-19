package com.busquedas.api.dto;

import java.math.BigDecimal;
import java.util.UUID;
import lombok.Data;

@Data
public class PublicacionDTO {
    private UUID idUsuario;
    private String nombreUsuario;
    private String telefonoUsuario;
    private String telefonoOpcional;
    private String nombreMascota;
    private String caracteristicaMascota1;
    private String caracteristicaMascota2;
    private String caracteristicaMascota3;
    private String descripcionFechaHoraPerdido;
    private String ubicacionPerdido;
    private String ciudadDistrito;
    private Double latitud;
    private Double longitud;
    private BigDecimal monto;
    private String estadoBusqueda;
    private String fotoUrl;
}