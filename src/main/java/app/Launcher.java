package app;

import javafx.application.Application;

/**
 * Lanzador independiente para IntelliJ y para el plugin javafx-maven-plugin.
 * Evita el error "JavaFX runtime components are missing" al ejecutar desde el IDE.
 */
public class Launcher {

    public static void main(String[] args) {
        Application.launch(AppJavaFx.class, args);
    }
}
