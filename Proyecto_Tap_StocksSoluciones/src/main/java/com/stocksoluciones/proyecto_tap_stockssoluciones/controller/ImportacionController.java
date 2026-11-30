
package com.stocksoluciones.proyecto_tap_stockssoluciones.controller;

import com.stocksoluciones.proyecto_tap_stockssoluciones.dao.ImportacionDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;

public class ImportacionController {

    @FXML
    private Label lblMensaje;

    private ImportacionDAO importacionDAO = new ImportacionDAO();

    @FXML
    public void importarCSV() {

        FileChooser selector = new FileChooser();
        selector.setTitle("Seleccionar archivo CSV");
        selector.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Archivos CSV", "*.csv")
        );

        Stage ventana = (Stage) lblMensaje.getScene().getWindow();

        File archivo = selector.showOpenDialog(ventana);

        if (archivo != null) {
            int cantidad = importacionDAO.importarProductosCSV(archivo);

            lblMensaje.setText(
                    "Productos importados: " + cantidad
            );
        }
    }
}
