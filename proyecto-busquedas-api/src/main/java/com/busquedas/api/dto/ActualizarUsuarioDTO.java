package com.busquedas.api.dto;

import lombok.Data;

@Data
public class ActualizarUsuarioDTO {
    private String nombre;
    private String correo;
    private String telefono;
}