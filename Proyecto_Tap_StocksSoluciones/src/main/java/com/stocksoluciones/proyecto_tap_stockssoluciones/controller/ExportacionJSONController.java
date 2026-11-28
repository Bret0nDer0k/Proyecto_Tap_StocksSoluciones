
package com.stocksoluciones.proyecto_tap_stockssoluciones.controller;

import com.stocksoluciones.proyecto_tap_stockssoluciones.dao.ExportacionJSONDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;

public class ExportacionJSONController {

    @FXML
    private Label lblMensaje;

    private ExportacionJSONDAO exportacionDAO = new ExportacionJSONDAO();

    @FXML
    public void exportarJSON() {

        FileChooser selector = new FileChooser();
        selector.setTitle("Guardar inventario JSON");
        selector.setInitialFileName("inventario.json");

        selector.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Archivos JSON", "*.json")
        );

        Stage ventana = (Stage) lblMensaje.getScene().getWindow();

        File archivo = selector.showSaveDialog(ventana);

        if (archivo != null) {
            exportacionDAO.exportarProductosJSON(archivo);
            lblMensaje.setText("Archivo exportado: " + archivo.getName());
        }
    }
}
