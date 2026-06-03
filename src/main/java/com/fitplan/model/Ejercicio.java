package com.fitplan.model;

public class Ejercicio {

    private String id;
    private String nombre;
    private int series;
    private int repeticiones;
    private int descansoSegundos;
    private String grupoMuscular;
    private ObjetivoFisico objetivo;

    public Ejercicio(String id, String nombre, int series, int repeticiones,
                     int descansoSegundos, String grupoMuscular, ObjetivoFisico objetivo) {
        this.id = id;
        this.nombre = nombre;
        this.series = series;
        this.repeticiones = repeticiones;
        this.descansoSegundos = descansoSegundos;
        this.grupoMuscular = grupoMuscular;
        this.objetivo = objetivo;
    }

    public String getId()                  { return id; }
    public void setId(String id)           { this.id = id; }
    public String getNombre()              { return nombre; }
    public int getSeries()                 { return series; }
    public int getRepeticiones()           { return repeticiones; }
    public int getDescansoSegundos()       { return descansoSegundos; }
    public String getGrupoMuscular()       { return grupoMuscular; }
    public ObjetivoFisico getObjetivo()    { return objetivo; }
}
