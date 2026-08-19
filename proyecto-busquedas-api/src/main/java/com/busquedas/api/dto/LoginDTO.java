package com.busquedas.api.dto;

import lombok.Data;

@Data
public class LoginDTO {
    private String correo;
    private String password;
}