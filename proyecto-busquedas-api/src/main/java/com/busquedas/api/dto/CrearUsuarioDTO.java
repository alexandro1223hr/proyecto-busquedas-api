package com.busquedas.api.dto;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CrearUsuarioDTO {

	private String nombre;
    private String correo;
    private String telefono;
    private String password;
}
