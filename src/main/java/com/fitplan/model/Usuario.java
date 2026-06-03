package com.fitplan.model;

public abstract class Usuario {

    private String id;
    private String nombre;
    private String correo;
    private String contrasena;
    private boolean activo;

    protected Usuario(String id, String nombre, String correo,
                      String contrasena, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.contrasena = contrasena;
        this.activo = activo;
    }

    public abstract String getRol();

    public String getId()                    { return id; }
    public void setId(String id)             { this.id = id; }
    public String getNombre()                { return nombre; }
    public void setNombre(String nombre)     { this.nombre = nombre; }
    public String getCorreo()                { return correo; }
    public void setCorreo(String correo)     { this.correo = correo; }
    public String getContrasena()            { return contrasena; }
    public void setContrasena(String c)      { this.contrasena = c; }
    public boolean isActivo()                { return activo; }
    public void setActivo(boolean activo)    { this.activo = activo; }
}
