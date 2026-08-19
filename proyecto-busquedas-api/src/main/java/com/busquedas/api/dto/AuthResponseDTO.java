package com.busquedas.api.dto;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponseDTO {
    private String token;
    private UUID idUsuario;
    private String nombre;
    private String correo;
}