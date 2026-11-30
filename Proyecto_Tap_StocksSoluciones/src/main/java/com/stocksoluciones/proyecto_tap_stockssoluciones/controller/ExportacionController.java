package com.stocksoluciones.proyecto_tap_stockssoluciones.controller;

import com.stocksoluciones.proyecto_tap_stockssoluciones.dao.ExportacionDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;

public class ExportacionController {

    @FXML
    private Label lblMensaje;

    private ExportacionDAO exportacionDAO = new ExportacionDAO();

    @FXML
    public void exportarCSV() {

        FileChooser selector = new FileChooser();

        selector.setTitle("Guardar inventario CSV");
        selector.setInitialFileName("inventario.csv");

        selector.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Archivos CSV", "*.csv")
        );

        Stage ventana = (Stage) lblMensaje.getScene().getWindow();

        File archivo = selector.showSaveDialog(ventana);

        if (archivo != null) {

            exportacionDAO.exportarProductosCSV(archivo);

            lblMensaje.setText("Archivo exportado: " + archivo.getName());
        }
    }
}