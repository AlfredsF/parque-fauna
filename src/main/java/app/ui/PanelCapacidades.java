package app.ui;

import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import modelo.Animal;
import servicios.ParqueFauna;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Panel que muestra las seis colecciones de capacidades sincronizadas. */
public class PanelCapacidades implements PanelParque {

    private final ParqueFauna parque;
    private final Map<String, ListView<String>> listas = new LinkedHashMap<>();
    private final Map<String, Label> titulos = new LinkedHashMap<>();
    private final VBox vista;

    public PanelCapacidades(ParqueFauna parque) {
        this.parque = parque;

        Label titulo = new Label("Clasificación por capacidad");
        titulo.getStyleClass().add("section-title");
        Label ayuda = new Label("Cada animal aparece únicamente en las listas de las interfaces que implementa.");
        ayuda.getStyleClass().add("hint");
        ayuda.setWrapText(true);

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(12);
        for (int i = 0; i < 3; i++) {
            ColumnConstraints columna = new ColumnConstraints();
            columna.setPercentWidth(100.0 / 3);
            grid.getColumnConstraints().add(columna);
        }

        int indice = 0;
        for (String capacidad : ParqueFauna.CAPACIDADES) {
            Label etiqueta = new Label(capacidad);
            etiqueta.getStyleClass().add("section-title");
            ListView<String> lista = new ListView<>();
            lista.setPrefHeight(230);
            VBox caja = new VBox(8, etiqueta, lista);
            caja.getStyleClass().add("card");
            VBox.setVgrow(lista, Priority.ALWAYS);
            GridPane.setHgrow(caja, Priority.ALWAYS);
            GridPane.setVgrow(caja, Priority.ALWAYS);
            grid.add(caja, indice % 3, indice / 3);
            listas.put(capacidad, lista);
            titulos.put(capacidad, etiqueta);
            indice++;
        }

        VBox tarjeta = new VBox(12, titulo, ayuda, grid);
        tarjeta.getStyleClass().add("card");

        vista = new VBox(tarjeta);
        vista.getStyleClass().add("content");
        VBox.setVgrow(vista, Priority.ALWAYS);

        refrescar();
    }

    @Override
    public Node getVista() {
        return vista;
    }

    @Override
    public void refrescar() {
        for (String capacidad : ParqueFauna.CAPACIDADES) {
            List<Animal> animales = parque.clasificarPorCapacidad(capacidad);
            ListView<String> lista = listas.get(capacidad);
            lista.getItems().clear();
            for (Animal animal : animales) {
                lista.getItems().add("#" + animal.getId() + " " + animal.getNombre()
                        + " (" + animal.getClass().getSimpleName() + ")");
            }
            titulos.get(capacidad).setText(capacidad + " (" + animales.size() + ")");
        }
    }
}
