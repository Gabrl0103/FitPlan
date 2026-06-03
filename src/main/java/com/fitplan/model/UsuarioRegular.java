package com.fitplan.model;

public class UsuarioRegular extends Usuario {

    private PerfilFisico perfilFisico;

    public UsuarioRegular(String id, String nombre, String correo,
                          String contrasena, boolean activo) {
        super(id, nombre, correo, contrasena, activo);
    }

    @Override
    public String getRol() { return "usuario"; }

    public boolean tienePerfilCompleto()           { return perfilFisico != null; }
    public PerfilFisico getPerfilFisico()          { return perfilFisico; }
    public void setPerfilFisico(PerfilFisico p)    { this.perfilFisico = p; }
}
