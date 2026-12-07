package app.ui;

import javafx.scene.Node;

/** Contrato común de los paneles JavaFX para refrescarse al cambiar de pestaña. */
public interface PanelParque {

    Node getVista();

    void refrescar();
}
