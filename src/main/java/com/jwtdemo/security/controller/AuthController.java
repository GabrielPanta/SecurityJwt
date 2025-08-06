package com.jwtdemo.security.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jwtdemo.security.dto.AuthResponse;
import com.jwtdemo.security.dto.LoginRequest;
import com.jwtdemo.security.model.Usuario;
import com.jwtdemo.security.security.JwtUtil;
import com.jwtdemo.security.service.UsuarioService;


@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final JwtUtil jwtUtil;
    private final UsuarioService usuarioService;

    public AuthController(JwtUtil jwtUtil, UsuarioService usuarioService) {
        this.jwtUtil = jwtUtil;
        this.usuarioService = usuarioService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        Usuario usuario = usuarioService.validarUsuario(request.getEmail(), request.getPassword());
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciales inválidas");
        }
        String token = jwtUtil.generarToken(usuario.getEmail(), usuario.getRol());
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @GetMapping("/protegido")
    public String recursoProtegido() {
        return "Accediste a un recurso protegido ✅";
    }
}
