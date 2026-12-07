package app.ui;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

import java.util.Optional;

/** Diálogos y conversiones comunes de la interfaz JavaFX. */
public final class UtilUi {

    private UtilUi() {
    }

    public static void info(String titulo, String mensaje) {
        crear(Alert.AlertType.INFORMATION, titulo, mensaje).showAndWait();
    }

    public static void error(String titulo, String mensaje) {
        crear(Alert.AlertType.ERROR, titulo, mensaje).showAndWait();
    }

    public static boolean confirmar(String titulo, String mensaje) {
        Optional<ButtonType> respuesta = crear(Alert.AlertType.CONFIRMATION, titulo, mensaje).showAndWait();
        return respuesta.isPresent() && respuesta.get() == ButtonType.OK;
    }

    public static Integer entero(String texto) {
        try {
            return Integer.valueOf(texto.trim());
        } catch (RuntimeException ex) {
            return null;
        }
    }

    public static Double decimal(String texto) {
        try {
            return Double.valueOf(texto.trim().replace(',', '.'));
        } catch (RuntimeException ex) {
            return null;
        }
    }

    private static Alert crear(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        return alert;
    }
}
