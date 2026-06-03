package com.fitplan.model;

import java.time.LocalDate;

public class RegistroProgreso {

    private String id;
    private String usuarioId;
    private LocalDate fecha;
    private double peso;
    private String notas;

    public RegistroProgreso(String id, String usuarioId, LocalDate fecha,
                            double peso, String notas) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.fecha = fecha;
        this.peso = peso;
        this.notas = notas;
    }

    public String getId()                   { return id; }
    public void setId(String id)            { this.id = id; }
    public String getUsuarioId()            { return usuarioId; }
    public LocalDate getFecha()             { return fecha; }
    public void setFecha(LocalDate fecha)   { this.fecha = fecha; }
    public double getPeso()                 { return peso; }
    public void setPeso(double peso)        { this.peso = peso; }
    public String getNotas()                { return notas; }
    public void setNotas(String notas)      { this.notas = notas; }
}
