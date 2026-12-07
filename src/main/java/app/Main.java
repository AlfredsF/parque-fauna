package app;

import app.consola.MenuConsola;
import servicios.ParqueFauna;

import java.util.Scanner;

/** Punto de entrada del menú de consola exigido por la tarea. */
public class Main {

    public static void main(String[] args) {
        ParqueFauna parque = new ParqueFauna();
        try (Scanner scanner = new Scanner(System.in)) {
            new MenuConsola(parque, scanner).ejecutar();
        }
    }
}
