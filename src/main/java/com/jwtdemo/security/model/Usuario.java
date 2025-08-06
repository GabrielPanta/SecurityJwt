package com.jwtdemo.security.model;

public class Usuario {
   private String email;
    private String rol;

    public Usuario(String email, String rol) {
        this.email = email;
        this.rol = rol;
    }

    public String getEmail() {
        return email;
    }

    public String getRol() {
        return rol;
    } 
}
