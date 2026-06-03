package com.fitplan.model;

public class RecomendacionNutricional {

    private final int caloriasEstimadas;
    private final double proteinasGramos;
    private final double carbohidratosGramos;
    private final double grasasGramos;
    private final ObjetivoFisico objetivo;

    public RecomendacionNutricional(int caloriasEstimadas, double proteinasGramos,
                                    double carbohidratosGramos, double grasasGramos,
                                    ObjetivoFisico objetivo) {
        this.caloriasEstimadas   = caloriasEstimadas;
        this.proteinasGramos     = proteinasGramos;
        this.carbohidratosGramos = carbohidratosGramos;
        this.grasasGramos        = grasasGramos;
        this.objetivo            = objetivo;
    }

    public int getCaloriasEstimadas()        { return caloriasEstimadas; }
    public double getProteinasGramos()       { return proteinasGramos; }
    public double getCarbohidratosGramos()   { return carbohidratosGramos; }
    public double getGrasasGramos()          { return grasasGramos; }
    public ObjetivoFisico getObjetivo()      { return objetivo; }
}
