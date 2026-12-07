package app.ui;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.util.StringConverter;
import modelo.Animal;
import servicios.ParqueFauna;

/** Panel para ejecutar las seis actividades y ver el consumo de energía. */
public class PanelActividades implements PanelParque {

    private final ParqueFauna parque;
    private final ComboBox<Animal> cmbAnimal = new ComboBox<>();
    private final Label lblEnergia = new Label("Energía: -");
    private final Label lblCapacidades = new Label("Capacidades: -");
    private final Label lblResultado = new Label("Seleccione un animal y una actividad.");
    private final VBox vista;

    public PanelActividades(ParqueFauna parque) {
        this.parque = parque;

        Label titulo = new Label("Ejecutar actividad");
        titulo.getStyleClass().add("section-title");
        Label ayuda = new Label("Solo se permiten actividades que la especie implementa. "
                + "Si la energía no alcanza, la actividad se rechaza y la energía no cambia.");
        ayuda.getStyleClass().add("hint");
        ayuda.setWrapText(true);

        cmbAnimal.setMaxWidth(Double.MAX_VALUE);
        cmbAnimal.setConverter(new StringConverter<>() {
            @Override
            public String toString(Animal animal) {
                return animal == null ? "" : "#" + animal.getId() + " " + animal.getNombre()
                        + " (" + animal.getClass().getSimpleName() + ")";
            }

            @Override
            public Animal fromString(String texto) {
                return null;
            }
        });
        cmbAnimal.setOnAction(evento -> actualizarInfo());

        lblEnergia.getStyleClass().add("stat-value");
        lblCapacidades.getStyleClass().add("hint");
        lblResultado.getStyleClass().add("hint");
        lblResultado.setWrapText(true);

        HBox info = new HBox(30, lblEnergia, lblCapacidades);
        info.setPadding(new Insets(8, 0, 8, 0));

        GridPane botones = new GridPane();
        botones.setHgap(10);
        botones.setVgap(10);
        botones.add(boton("Volar (-15)", "Volador", Animal.COSTO_VOLAR, "voló"), 0, 0);
        botones.add(boton("Nadar (-10)", "Nadador", Animal.COSTO_NADAR, "nadó"), 1, 0);
        botones.add(boton("Caminar (-5)", "Caminante", Animal.COSTO_CAMINAR, "caminó"), 2, 0);
        botones.add(boton("Trepar (-12)", "Trepador", Animal.COSTO_TREPAR, "trepó"), 0, 1);
        botones.add(boton("Correr (-20)", "Corredor", Animal.COSTO_CORRER, "corrió"), 1, 1);
        botones.add(boton("Bucear (-18)", "Buceador", Animal.COSTO_BUCEAR, "buceó"), 2, 1);

        VBox seleccion = new VBox(6, new Label("Animal"), cmbAnimal);
        ((Label) seleccion.getChildren().get(0)).getStyleClass().add("field-label");

        VBox tarjeta = new VBox(12, titulo, ayuda, seleccion, info, botones, lblResultado);
        tarjeta.getStyleClass().add("card");

        vista = new VBox(tarjeta);
        vista.getStyleClass().add("content");
        VBox.setVgrow(vista, Priority.ALWAYS);

        refrescar();
    }

    private Button boton(String texto, String capacidad, int costo, String verbo) {
        Button boton = new Button(texto);
        boton.setMaxWidth(Double.MAX_VALUE);
        boton.setOnAction(evento -> ejecutar(capacidad, costo, verbo));
        return boton;
    }

    private void ejecutar(String capacidad, int costo, String verbo) {
        Animal animal = cmbAnimal.getValue();
        if (animal == null) {
            UtilUi.error("Sin animal", "Seleccione un animal.");
            return;
        }
        if (!ParqueFauna.capacidadesDe(animal).contains(capacidad)) {
            UtilUi.error("Capacidad no soportada", animal.getNombre() + " ("
                    + animal.getClass().getSimpleName() + ") no puede " + verbo + ".");
            return;
        }
        if (!animal.tieneEnergia(costo)) {
            UtilUi.error("Energía insuficiente", "Energía actual: " + animal.getEnergia()
                    + "\nCosto: " + costo + "\nLa energía no cambia.");
            return;
        }
        int anterior = animal.getEnergia();
        animal.ejecutarActividad(costo);
        lblResultado.setText(animal.getNombre() + " " + verbo + ". Energía: "
                + anterior + " -> " + animal.getEnergia() + ".");
        actualizarInfo();
    }

    private void actualizarInfo() {
        Animal animal = cmbAnimal.getValue();
        if (animal == null) {
            lblEnergia.setText("Energía: -");
            lblCapacidades.setText("Capacidades: -");
            return;
        }
        lblEnergia.setText("Energía: " + animal.getEnergia() + "/100");
        lblCapacidades.setText("Capacidades: "
                + String.join(", ", ParqueFauna.capacidadesDe(animal)));
    }

    @Override
    public Node getVista() {
        return vista;
    }

    @Override
    public void refrescar() {
        Animal anterior = cmbAnimal.getValue();
        cmbAnimal.getItems().setAll(parque.listarAnimales());
        if (anterior != null) {
            for (Animal animal : cmbAnimal.getItems()) {
                if (animal.getId() == anterior.getId()) {
                    cmbAnimal.setValue(animal);
                    break;
                }
            }
        }
        if (cmbAnimal.getValue() == null && !cmbAnimal.getItems().isEmpty()) {
            cmbAnimal.getSelectionModel().selectFirst();
        }
        actualizarInfo();
    }
}
