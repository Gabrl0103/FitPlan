package com.fitplan.model;

public class Administrador extends Usuario {

    public Administrador(String id, String nombre, String correo,
                         String contrasena, boolean activo) {
        super(id, nombre, correo, contrasena, activo);
    }

    @Override
    public String getRol() { return "admin"; }

    public void gestionarUsuarios() {}
}
