
package com.stocksoluciones.proyecto_tap_stockssoluciones.controller;

import com.stocksoluciones.proyecto_tap_stockssoluciones.dao.ImportacionJSONDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;

public class ImportacionJSONController {

    @FXML
    private Label lblMensaje;

    private ImportacionJSONDAO importacionDAO = new ImportacionJSONDAO();

    @FXML
    public void importarJSON() {

        FileChooser selector = new FileChooser();
        selector.setTitle("Seleccionar archivo JSON");

        selector.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Archivos JSON", "*.json")
        );

        Stage ventana = (Stage) lblMensaje.getScene().getWindow();

        File archivo = selector.showOpenDialog(ventana);

        if (archivo != null) {

            int cantidad = importacionDAO.importarProductosJSON(archivo);

            lblMensaje.setText(
                    "Productos importados: " + cantidad
            );
        }
    }
}
