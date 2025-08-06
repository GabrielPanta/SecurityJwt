package com.jwtdemo.security.service;

import org.springframework.stereotype.Service;

import com.jwtdemo.security.model.Usuario;

@Service
public class UsuarioService {
    public Usuario validarUsuario(String email, String password) {
        // Simulación: usuario fijo para pruebas
        if ("admin@example.com".equals(email) && "1234".equals(password)) {
            return new Usuario(email, "ADMIN");
        }
        if ("cliente@example.com".equals(email) && "1234".equals(password)) {
            return new Usuario(email, "CLIENTE");
        }
        return null;
    }
}
