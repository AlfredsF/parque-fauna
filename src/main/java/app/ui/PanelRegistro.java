package app.ui;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.util.StringConverter;
import modelo.Animal;
import servicios.CatalogoEspecies;
import servicios.ParqueFauna;

/** Formulario JavaFX para registrar cualquiera de las 27 especies. */
public class PanelRegistro implements PanelParque {

    private final ParqueFauna parque;
    private final ComboBox<CatalogoEspecies.EspecieInfo> cmbEspecie = new ComboBox<>();
    private final TextField txtId = new TextField();
    private final TextField txtNombre = new TextField();
    private final TextField txtEdad = new TextField();
    private final TextField txtPeso = new TextField();
    private final TextField txtEnergia = new TextField("100");
    private final TextField txtHabitat = new TextField();
    private final TextField txtAlimentos = new TextField("0");
    private final TextField txtExtra = new TextField();
    private final Label lblExtra = new Label("Atributo adicional");
    private final VBox vista;

    public PanelRegistro(ParqueFauna parque) {
        this.parque = parque;

        Label titulo = new Label("Registrar un animal");
        titulo.getStyleClass().add("section-title");
        Label ayuda = new Label("Seleccione la especie, complete los datos y presione Registrar. "
                + "El ID debe ser único y positivo; la energía debe estar entre 0 y 100.");
        ayuda.getStyleClass().add("hint");
        ayuda.setWrapText(true);

        cmbEspecie.getItems().setAll(CatalogoEspecies.listar());
        cmbEspecie.setConverter(new StringConverter<>() {
            @Override
            public String toString(CatalogoEspecies.EspecieInfo info) {
                return info == null ? "" : info.nombreVisible() + " — " + info.tipo();
            }

            @Override
            public CatalogoEspecies.EspecieInfo fromString(String texto) {
                return null;
            }
        });
        cmbEspecie.getSelectionModel().selectFirst();
        cmbEspecie.setOnAction(evento -> aplicarEspecie());

        GridPane grid = new GridPane();
        grid.setHgap(18);
        grid.setVgap(12);
        ColumnConstraints c1 = new ColumnConstraints();
        c1.setPercentWidth(50);
        ColumnConstraints c2 = new ColumnConstraints();
        c2.setPercentWidth(50);
        grid.getColumnConstraints().addAll(c1, c2);

        grid.add(campo("Especie", cmbEspecie), 0, 0, 2, 1);
        grid.add(campo("ID", txtId), 0, 1);
        grid.add(campo("Nombre", txtNombre), 1, 1);
        grid.add(campo("Edad (años)", txtEdad), 0, 2);
        grid.add(campo("Peso (kg)", txtPeso), 1, 2);
        grid.add(campo("Energía (0-100)", txtEnergia), 0, 3);
        grid.add(campo("Hábitat", txtHabitat), 1, 3);
        grid.add(campo("Alimentaciones", txtAlimentos), 0, 4);
        grid.add(campoConEtiqueta(lblExtra, txtExtra), 1, 4);

        Button btnRegistrar = new Button("Registrar animal");
        btnRegistrar.getStyleClass().add("primary-button");
        btnRegistrar.setOnAction(evento -> registrar());
        Button btnLimpiar = new Button("Limpiar formulario");
        btnLimpiar.setOnAction(evento -> limpiar());

        HBox acciones = new HBox(10, btnRegistrar, btnLimpiar);
        acciones.setPadding(new Insets(8, 0, 0, 0));

        VBox tarjeta = new VBox(16, titulo, ayuda, grid, acciones);
        tarjeta.getStyleClass().add("card");

        vista = new VBox(tarjeta);
        vista.getStyleClass().add("content");

        aplicarEspecie();
        limpiar();
    }

    private VBox campo(String etiqueta, Control control) {
        Label label = new Label(etiqueta);
        label.getStyleClass().add("field-label");
        control.setMaxWidth(Double.MAX_VALUE);
        VBox caja = new VBox(6, label, control);
        HBox.setHgrow(caja, Priority.ALWAYS);
        return caja;
    }

    private VBox campoConEtiqueta(Label etiqueta, Control control) {
        etiqueta.getStyleClass().add("field-label");
        control.setMaxWidth(Double.MAX_VALUE);
        VBox caja = new VBox(6, etiqueta, control);
        HBox.setHgrow(caja, Priority.ALWAYS);
        return caja;
    }

    private void aplicarEspecie() {
        CatalogoEspecies.EspecieInfo info = cmbEspecie.getValue();
        if (info == null) {
            return;
        }
        lblExtra.setText(info.etiquetaExtra());
        txtExtra.setPromptText(info.valorExtraDefecto());
        txtExtra.setText(info.valorExtraDefecto());
    }

    private void registrar() {
        CatalogoEspecies.EspecieInfo info = cmbEspecie.getValue();
        if (info == null) {
            UtilUi.error("Registro rechazado", "Debe seleccionar una especie.");
            return;
        }

        Integer id = UtilUi.entero(txtId.getText());
        Integer edad = UtilUi.entero(txtEdad.getText());
        Double peso = UtilUi.decimal(txtPeso.getText());
        Integer energia = UtilUi.entero(txtEnergia.getText());
        Integer alimentos = UtilUi.entero(txtAlimentos.getText());

        if (id == null || edad == null || peso == null || energia == null || alimentos == null) {
            UtilUi.error("Datos inválidos", "ID, edad, peso, energía y alimentaciones deben ser numéricos.");
            return;
        }

        String extra = txtExtra.getText().isBlank() ? info.valorExtraDefecto() : txtExtra.getText();
        try {
            Animal animal = CatalogoEspecies.crear(info.clase(), id, txtNombre.getText(), edad, peso,
                    energia, txtHabitat.getText(), alimentos, extra);
            if (parque.registrar(animal)) {
                UtilUi.info("Registro exitoso", "Se registró " + animal + ".\nCapacidades: "
                        + String.join(", ", ParqueFauna.capacidadesDe(animal)) + ".");
                limpiar();
            } else {
                UtilUi.error("Registro rechazado", "El ID " + id + " ya está registrado.");
            }
        } catch (IllegalArgumentException ex) {
            UtilUi.error("Registro rechazado", ex.getMessage());
        }
    }

    private void limpiar() {
        txtId.setText(String.valueOf(parque.siguienteIdDisponible()));
        txtNombre.clear();
        txtEdad.clear();
        txtPeso.clear();
        txtEnergia.setText("100");
        txtHabitat.clear();
        txtAlimentos.setText("0");
        aplicarEspecie();
    }

    @Override
    public Node getVista() {
        return vista;
    }

    @Override
    public void refrescar() {
        if (txtId.getText().isBlank()) {
            txtId.setText(String.valueOf(parque.siguienteIdDisponible()));
        }
        CatalogoEspecies.EspecieInfo info = cmbEspecie.getValue();
        if (info != null) {
            lblExtra.setText(info.etiquetaExtra());
            txtExtra.setPromptText(info.valorExtraDefecto());
        }
    }
}
