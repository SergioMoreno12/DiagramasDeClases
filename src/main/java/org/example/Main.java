package org.example;

//Para este ejemplo, he elegido la relación de Composición

public class Main {
    public static void main(String[] args) {

        // Creamos la computadora.
        // No creamos el procesador afuera; la computadora se encarga de crearlo.

        Computadora miLaptop = new Computadora("Dell XPS", "Intel i7", 3.5);
        miLaptop.encender();

    }
}