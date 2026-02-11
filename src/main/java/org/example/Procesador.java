package org.example;

public class Procesador {
    //Atributos
    private String modelo;
    private double frecuenciaGHz;

    //Constructores

    public Procesador() {

    }

    public Procesador(String modelo, double frecuenciaGHz) {
        this.modelo = modelo;
        this.frecuenciaGHz = frecuenciaGHz;
    }

    //Metodos

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getFrecuenciaGHz() {
        return frecuenciaGHz;
    }

    public void setFrecuenciaGHz(double frecuenciaGHz) {
        this.frecuenciaGHz = frecuenciaGHz;
    }

    @Override
    public String toString() {
        return "Procesador{" +
                "modelo='" + modelo + '\'' +
                ", frecuenciaGHz=" + frecuenciaGHz +
                '}';
    }

    public String detalles() {
        return "Procesador: " + modelo + " a " + frecuenciaGHz + "GHz";
    }
}
