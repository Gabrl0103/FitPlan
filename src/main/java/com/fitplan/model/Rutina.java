package com.fitplan.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Rutina {

    private String id;
    private String usuarioId;
    private String nombre;
    private ObjetivoFisico objetivo;
    private LocalDate fechaCreacion;
    private boolean completada;
    private final List<Ejercicio> ejercicios;

    public Rutina(String id, String usuarioId, String nombre, ObjetivoFisico objetivo,
                  LocalDate fechaCreacion, boolean completada) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.nombre = nombre;
        this.objetivo = objetivo;
        this.fechaCreacion = fechaCreacion;
        this.completada = completada;
        this.ejercicios = new ArrayList<>();
    }

    public void agregarEjercicio(Ejercicio e) {
        if (e != null) ejercicios.add(e);
    }

    public List<Ejercicio> getEjercicios() {
        return Collections.unmodifiableList(ejercicios);
    }

    public void setEjercicios(List<Ejercicio> lista) {
        this.ejercicios.clear();
        if (lista != null) this.ejercicios.addAll(lista);
    }

    public String getId()                       { return id; }
    public void setId(String id)                { this.id = id; }
    public String getUsuarioId()                { return usuarioId; }
    public String getNombre()                   { return nombre; }
    public void setNombre(String nombre)        { this.nombre = nombre; }
    public ObjetivoFisico getObjetivo()         { return objetivo; }
    public LocalDate getFechaCreacion()         { return fechaCreacion; }
    public boolean isCompletada()               { return completada; }
    public void setCompletada(boolean c)        { this.completada = c; }
}
