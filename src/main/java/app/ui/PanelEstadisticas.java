package app.ui;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import servicios.Estadisticas;
import servicios.ParqueFauna;

import java.util.Locale;

/** Panel de estadísticas calculadas en tiempo real. */
public class PanelEstadisticas implements PanelParque {

    private final ParqueFauna parque;
    private final Label lblTotal = new Label("0");
    private final Label lblEdad = new Label("0.00");
    private final Label lblPeso = new Label("0.00");
    private final Label lblEnergia = new Label("0.00");
    private final TextArea area = new TextArea();
    private final VBox vista;

    public PanelEstadisticas(ParqueFauna parque) {
        this.parque = parque;

        Label titulo = new Label("Estadísticas del parque");
        titulo.getStyleClass().add("section-title");
        Label ayuda = new Label("Los valores se recalculan con los datos actuales. "
                + "Si el parque está vacío se muestran ceros, sin divisiones para cero.");
        ayuda.getStyleClass().add("hint");
        ayuda.setWrapText(true);

        HBox tarjetas = new HBox(12,
                tarjeta("Animales", lblTotal),
                tarjeta("Promedio de edad", lblEdad),
                tarjeta("Promedio de peso", lblPeso),
                tarjeta("Promedio de energía", lblEnergia));
        HBox.setHgrow(tarjetas, Priority.ALWAYS);

        area.setEditable(false);
        area.setWrapText(false);
        area.setPrefRowCount(18);
        VBox.setVgrow(area, Priority.ALWAYS);

        VBox tarjeta = new VBox(12, titulo, ayuda, tarjetas, area);
        tarjeta.getStyleClass().add("card");
        VBox.setVgrow(tarjeta, Priority.ALWAYS);

        vista = new VBox(tarjeta);
        vista.getStyleClass().add("content");
        VBox.setVgrow(vista, Priority.ALWAYS);

        refrescar();
    }

    private VBox tarjeta(String etiqueta, Label valor) {
        Label texto = new Label(etiqueta);
        texto.getStyleClass().add("stat-label");
        valor.getStyleClass().add("stat-value");
        VBox caja = new VBox(4, valor, texto);
        caja.getStyleClass().add("card");
        caja.setPadding(new Insets(12));
        HBox.setHgrow(caja, Priority.ALWAYS);
        caja.setMaxWidth(Double.MAX_VALUE);
        return caja;
    }

    @Override
    public Node getVista() {
        return vista;
    }

    @Override
    public void refrescar() {
        Estadisticas estadisticas = parque.calcularEstadisticas();
        lblTotal.setText(String.valueOf(estadisticas.getTotal()));
        lblEdad.setText(String.format(Locale.getDefault(), "%.2f", estadisticas.getPromedioEdad()));
        lblPeso.setText(String.format(Locale.getDefault(), "%.2f", estadisticas.getPromedioPeso()));
        lblEnergia.setText(String.format(Locale.getDefault(), "%.2f", estadisticas.getPromedioEnergia()));
        area.setText(estadisticas.resumen());
    }
}
