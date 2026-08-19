package com.busquedas.api.service;

import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.busquedas.api.dto.ActualizarPasswordDTO;
import com.busquedas.api.dto.AuthResponseDTO;
import com.busquedas.api.dto.LoginDTO;
import com.busquedas.api.entity.Usuario;
import com.busquedas.api.repository.UsuarioRepository;
import com.busquedas.api.security.JwtUtil;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public AuthResponseDTO login(LoginDTO loginDTO) {
        Usuario usuario = usuarioRepository.findByCorreoAndEliminadoFalse(loginDTO.getCorreo())
                .orElseThrow(() -> new RuntimeException("Credenciales inválidas"));

        if (!passwordEncoder.matches(loginDTO.getPassword(), usuario.getPassword())) {
            throw new RuntimeException("Credenciales inválidas");
        }

        String token = jwtUtil.generarToken(usuario.getId());
        return new AuthResponseDTO(token, usuario.getId(), usuario.getNombre(), usuario.getCorreo());
    }
    
    public boolean actualizarPassword(UUID idUsuario, ActualizarPasswordDTO dto) {
        Usuario usuario = usuarioRepository.findById(idUsuario).orElse(null);

        if (usuario == null || Boolean.TRUE.equals(usuario.getEliminado())) {
            return false;
        }

        if (!passwordEncoder.matches(dto.getPasswordActual(), usuario.getPassword())) {
            throw new IllegalArgumentException("La contraseña actual es incorrecta");
        }

        usuario.setPassword(passwordEncoder.encode(dto.getNuevaPassword()));
        usuarioRepository.save(usuario);
        return true;
    }
}