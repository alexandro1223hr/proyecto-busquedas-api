package com.busquedas.api.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "publicaciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Publicacion {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
    private UUID idPublicacion;
	
	@ManyToOne
	@JoinColumn(name = "id_usuario", nullable = false)
	private Usuario usuario;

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

    private LocalDateTime fechaHoraPublicacion;

    private LocalDateTime fechaHoraActualizacion;

    private String fotoUrl;
    
    private Boolean eliminado;

}
