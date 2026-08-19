package com.busquedas.api.controller;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.busquedas.api.dto.ActualizarPasswordDTO;
import com.busquedas.api.dto.AuthResponseDTO;
import com.busquedas.api.dto.LoginDTO;
import com.busquedas.api.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody LoginDTO loginDTO) {
        return ResponseEntity.ok(authService.login(loginDTO));
    }
    
    @PutMapping("/password/{idUsuario}")
    public ResponseEntity<Void> actualizarPassword(@PathVariable UUID idUsuario, @RequestBody ActualizarPasswordDTO dto) {

        boolean actualizado = authService.actualizarPassword(idUsuario, dto);
        if (!actualizado) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}