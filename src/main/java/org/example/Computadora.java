package org.example;

public class Computadora {
    //Atributos
    private String marca;
    // RELACIÓN: La Computadora "tiene un" Procesador
    private Procesador cpu;

    //Constructores
    public Computadora() {

    }

    public Computadora(String marca, String modeloCPU, double velocidadCPU) {
        this.marca = marca;

        // Esto es composición:
        // Instanciamos el procesador DENTRO del constructor de la Computadora.
        // El ciclo de vida del procesador depende totalmente de la computadora.

        this.cpu = new Procesador(modeloCPU, velocidadCPU);
    }

    //Metodos

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Procesador getCpu() {
        return cpu;
    }

    public void setCpu(Procesador cpu) {
        this.cpu = cpu;
    }

    @Override
    public String toString() {
        return "Computadora{" +
                "marca='" + marca + '\'' +
                ", cpu=" + cpu +
                '}';
    }

    public void encender() {
        System.out.println("Encendiendo " + this.marca + "...");
        System.out.println("Cargando hardware -> " + this.cpu.detalles());
    }

    // Si la Computadora se elimina, la variable 'cpu' también se pierde, destruyendo el objeto Procesador.
}
