package app.ui;

import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import modelo.Animal;
import servicios.ParqueFauna;

import java.util.Locale;
import java.util.Optional;
import java.util.function.Function;

/** Tabla general de animales con acciones de cuidado y administración. */
public class PanelAnimales implements PanelParque {

    private final ParqueFauna parque;
    private final TableView<Animal> tabla = new TableView<>();
    private final Label lblConteo = new Label();
    private final VBox vista;

    public PanelAnimales(ParqueFauna parque) {
        this.parque = parque;

        Label titulo = new Label("Animales del parque");
        titulo.getStyleClass().add("section-title");
        lblConteo.getStyleClass().add("hint");

        configurarTabla();

        Button btnActualizar = boton("Actualizar", "secondary-button", evento -> refrescar());
        Button btnSonido = boton("Escuchar sonido", "", evento -> sonido());
        Button btnAlimentar = boton("Alimentar (+20)", "", evento -> alimentar(false));
        Button btnAlimentarCantidad = boton("Alimentar con cantidad...", "", evento -> alimentar(true));
        Button btnDescansar = boton("Descansar (+10)", "", evento -> descansar(false));
        Button btnDescansarMinutos = boton("Descansar por minutos...", "", evento -> descansar(true));
        Button btnDuplicar = boton("Duplicar", "", evento -> duplicar());
        Button btnEliminar = boton("Eliminar", "danger-button", evento -> eliminar());

        FlowPane acciones = new FlowPane(10, 10, btnActualizar, btnSonido, btnAlimentar,
                btnAlimentarCantidad, btnDescansar, btnDescansarMinutos, btnDuplicar, btnEliminar);
        acciones.setPadding(new Insets(4, 0, 4, 0));

        VBox tarjeta = new VBox(10, titulo, lblConteo, tabla, acciones);
        tarjeta.getStyleClass().add("card");
        VBox.setVgrow(tabla, Priority.ALWAYS);
        VBox.setVgrow(tarjeta, Priority.ALWAYS);

        vista = new VBox(tarjeta);
        vista.getStyleClass().add("content");
        VBox.setVgrow(vista, Priority.ALWAYS);

        refrescar();
    }

    private void configurarTabla() {
        tabla.getColumns().add(columna("ID", animal -> String.valueOf(animal.getId()), 50));
        tabla.getColumns().add(columna("Nombre", Animal::getNombre, 130));
        tabla.getColumns().add(columna("Especie", animal -> animal.getClass().getSimpleName(), 110));
        tabla.getColumns().add(columna("Tipo", Animal::obtenerTipoAnimal, 95));
        tabla.getColumns().add(columna("Edad", animal -> String.valueOf(animal.getEdad()), 60));
        tabla.getColumns().add(columna("Peso (kg)",
                animal -> String.format(Locale.getDefault(), "%.2f", animal.getPeso()), 85));
        tabla.getColumns().add(columna("Energía", animal -> String.valueOf(animal.getEnergia()), 70));
        tabla.getColumns().add(columna("Hábitat", Animal::getHabitat, 110));
        tabla.getColumns().add(columna("Alim.", animal -> String.valueOf(animal.getCantidadAlimentos()), 55));
        tabla.getColumns().add(columna("Capacidades",
                animal -> String.join(", ", ParqueFauna.capacidadesDe(animal)), 220));
        tabla.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tabla.setPlaceholder(new Label("No hay animales registrados. Use la pestaña Registrar."));
    }

    private javafx.scene.control.TableColumn<Animal, String> columna(
            String titulo, Function<Animal, String> valor, double ancho) {
        javafx.scene.control.TableColumn<Animal, String> columna = new javafx.scene.control.TableColumn<>(titulo);
        columna.setCellValueFactory(datos -> new ReadOnlyStringWrapper(valor.apply(datos.getValue())));
        columna.setPrefWidth(ancho);
        return columna;
    }

    private Button boton(String texto, String estilo, javafx.event.EventHandler<javafx.event.ActionEvent> accion) {
        Button boton = new Button(texto);
        if (!estilo.isEmpty()) {
            boton.getStyleClass().add(estilo);
        }
        boton.setOnAction(accion);
        return boton;
    }

    private Animal seleccionado() {
        Animal animal = tabla.getSelectionModel().getSelectedItem();
        if (animal == null) {
            UtilUi.error("Sin selección", "Seleccione un animal en la tabla.");
        }
        return animal;
    }

    private void sonido() {
        Animal animal = seleccionado();
        if (animal != null) {
            UtilUi.info("Sonido de " + animal.getNombre(), animal.getSonido());
        }
    }

    private void alimentar(boolean conCantidad) {
        Animal animal = seleccionado();
        if (animal == null) {
            return;
        }
        try {
            if (conCantidad) {
                TextInputDialog dialogo = new TextInputDialog("1");
                dialogo.setTitle("Alimentar animal");
                dialogo.setHeaderText("Cantidad de alimento para " + animal.getNombre());
                dialogo.setContentText("Unidades (cada una aporta 5 de energía):");
                Optional<String> respuesta = dialogo.showAndWait();
                if (respuesta.isEmpty()) {
                    return;
                }
                Integer cantidad = UtilUi.entero(respuesta.get());
                if (cantidad == null) {
                    UtilUi.error("Cantidad inválida", "Escriba un número entero.");
                    return;
                }
                animal.alimentar(cantidad);
            } else {
                animal.alimentar();
            }
            UtilUi.info("Alimentación", animal.getNombre() + " fue alimentado.\nEnergía: "
                    + animal.getEnergia() + "/100\nAlimentaciones: " + animal.getCantidadAlimentos());
            refrescar();
        } catch (IllegalArgumentException ex) {
            UtilUi.error("Alimentación rechazada", ex.getMessage());
        }
    }

    private void descansar(boolean conMinutos) {
        Animal animal = seleccionado();
        if (animal == null) {
            return;
        }
        try {
            if (conMinutos) {
                TextInputDialog dialogo = new TextInputDialog("30");
                dialogo.setTitle("Descanso");
                dialogo.setHeaderText("Minutos de descanso para " + animal.getNombre());
                dialogo.setContentText("Minutos (cada minuto aporta 1 de energía):");
                Optional<String> respuesta = dialogo.showAndWait();
                if (respuesta.isEmpty()) {
                    return;
                }
                Integer minutos = UtilUi.entero(respuesta.get());
                if (minutos == null) {
                    UtilUi.error("Minutos inválidos", "Escriba un número entero.");
                    return;
                }
                animal.descansar(minutos);
            } else {
                animal.descansar();
            }
            UtilUi.info("Descanso", animal.getNombre() + " descansó.\nEnergía: "
                    + animal.getEnergia() + "/100");
            refrescar();
        } catch (IllegalArgumentException ex) {
            UtilUi.error("Descanso rechazado", ex.getMessage());
        }
    }

    private void duplicar() {
        Animal animal = seleccionado();
        if (animal == null) {
            return;
        }
        Animal copia = parque.duplicar(animal.getId());
        if (copia == null) {
            UtilUi.error("Duplicación fallida", "No se pudo duplicar el animal.");
            return;
        }
        UtilUi.info("Copia creada", "Se creó " + copia + " con un ID nuevo e independiente.");
        refrescar();
    }

    private void eliminar() {
        Animal animal = seleccionado();
        if (animal == null) {
            return;
        }
        if (!UtilUi.confirmar("Eliminar animal", "¿Eliminar a " + animal.getNombre()
                + "? Se retirará de todas las colecciones.")) {
            return;
        }
        if (parque.eliminar(animal.getId())) {
            UtilUi.info("Animal eliminado", animal.getNombre() + " fue eliminado.");
        } else {
            UtilUi.error("Eliminación fallida", "El animal ya no existe.");
        }
        refrescar();
    }

    @Override
    public Node getVista() {
        return vista;
    }

    @Override
    public void refrescar() {
        tabla.setItems(FXCollections.observableArrayList(parque.listarAnimales()));
        tabla.refresh();
        lblConteo.setText("Total registrados: " + parque.totalAnimales()
                + " | Seleccione una fila para ejecutar acciones.");
    }
}
