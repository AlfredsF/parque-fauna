package app;

import app.ui.PanelActividades;
import app.ui.PanelAnimales;
import app.ui.PanelCapacidades;
import app.ui.PanelEstadisticas;
import app.ui.PanelParque;
import app.ui.PanelRegistro;
import app.ui.UtilUi;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import modelo.Aguila;
import modelo.Delfin;
import modelo.Elefante;
import modelo.Jaguar;
import modelo.Pato;
import modelo.Pulpo;
import servicios.ParqueFauna;

import java.util.List;
import java.util.Objects;

/** Aplicación JavaFX del sistema de gestión del parque de fauna. */
public class AppJavaFx extends Application {

    private final ParqueFauna parque = new ParqueFauna();
    private List<PanelParque> paneles;

    @Override
    public void start(Stage stage) {
        PanelAnimales panelAnimales = new PanelAnimales(parque);
        PanelRegistro panelRegistro = new PanelRegistro(parque);
        PanelActividades panelActividades = new PanelActividades(parque);
        PanelEstadisticas panelEstadisticas = new PanelEstadisticas(parque);
        PanelCapacidades panelCapacidades = new PanelCapacidades(parque);
        paneles = List.of(panelAnimales, panelRegistro, panelActividades,
                panelEstadisticas, panelCapacidades);

        TabPane tabs = new TabPane();
        tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        tabs.getTabs().addAll(
                new Tab("Animales", panelAnimales.getVista()),
                new Tab("Registrar", panelRegistro.getVista()),
                new Tab("Actividades", panelActividades.getVista()),
                new Tab("Estadísticas", panelEstadisticas.getVista()),
                new Tab("Capacidades", panelCapacidades.getVista())
        );
        tabs.getSelectionModel().selectedItemProperty().addListener((observable, anterior, actual) -> {
            if (actual != null && actual.getContent() instanceof PanelParque panel) {
                panel.refrescar();
            }
        });

        Label titulo = new Label("Parque de Fauna");
        titulo.getStyleClass().add("title");
        Label subtitulo = new Label("Sistema de gestión · JavaFX + POO · 27 especies");
        subtitulo.getStyleClass().add("subtitle");
        VBox marca = new VBox(2, titulo, subtitulo);

        Region espacio = new Region();
        HBox.setHgrow(espacio, Priority.ALWAYS);

        Button btnEjemplos = new Button("Cargar ejemplos");
        btnEjemplos.getStyleClass().add("secondary-button");
        btnEjemplos.setOnAction(evento -> cargarEjemplos(tabs));

        Button btnVaciar = new Button("Vaciar parque");
        btnVaciar.getStyleClass().add("danger-button");
        btnVaciar.setOnAction(evento -> vaciar());

        HBox cabecera = new HBox(16, marca, espacio, btnEjemplos, btnVaciar);
        cabecera.setAlignment(Pos.CENTER_LEFT);
        cabecera.getStyleClass().add("header");

        BorderPane raiz = new BorderPane();
        raiz.setTop(cabecera);
        raiz.setCenter(tabs);

        Scene escena = new Scene(raiz, 1280, 820);
        escena.getStylesheets().add(Objects.requireNonNull(
                getClass().getResource("/app/estilos.css")).toExternalForm());

        stage.setTitle("Parque de Fauna — Sistema de Gestión");
        stage.setMinWidth(1024);
        stage.setMinHeight(700);
        stage.setScene(escena);
        stage.show();
    }

    private void cargarEjemplos(TabPane tabs) {
        if (parque.totalAnimales() > 0 && !UtilUi.confirmar("Cargar ejemplos",
                "Esto reemplazará los animales actuales por seis ejemplos. ¿Continuar?")) {
            return;
        }
        parque.limpiar();
        parque.registrar(new Pato(1, "Lucas", 3, 1.2, 90, "Estanque", 1, 0.80));
        parque.registrar(new Elefante(2, "Dumbo", 12, 3200, 80, "Sabana", 2, "Escaso"));
        parque.registrar(new Delfin(3, "Flipper", 8, 180, 70, "Piscina marina", 1, "Liso"));
        parque.registrar(new Aguila(4, "Rayo", 5, 4.5, 95, "Aviario", 0, 1.80));
        parque.registrar(new Jaguar(5, "Manchas", 6, 95, 75, "Selva", 1, "Corto"));
        parque.registrar(new Pulpo(6, "Octavio", 2, 12, 60, "Acuario", 0, "Quitinoso"));
        refrescarTodo();
        tabs.getSelectionModel().select(0);
        UtilUi.info("Datos de ejemplo", "Se cargaron 6 animales de ejemplo.");
    }

    private void vaciar() {
        if (parque.totalAnimales() == 0) {
            UtilUi.info("Parque vacío", "No hay animales para eliminar.");
            return;
        }
        if (UtilUi.confirmar("Vaciar parque", "¿Eliminar todos los animales registrados?")) {
            parque.limpiar();
            refrescarTodo();
        }
    }

    private void refrescarTodo() {
        for (PanelParque panel : paneles) {
            panel.refrescar();
        }
    }
}
