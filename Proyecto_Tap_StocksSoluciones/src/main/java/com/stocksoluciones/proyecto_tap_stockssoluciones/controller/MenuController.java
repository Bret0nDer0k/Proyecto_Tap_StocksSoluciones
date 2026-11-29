
package com.stocksoluciones.proyecto_tap_stockssoluciones.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;
import javafx.event.ActionEvent;
import javafx.stage.Stage;

import java.io.IOException;

public class MenuController {

    @FXML
    private StackPane contenidoPrincipal;

    private Node vistaInicio;

    @FXML
    public void initialize() {
        vistaInicio = contenidoPrincipal.getChildren().get(0);
    }

    private void abrirVista(ActionEvent event, String archivo, String titulo) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/com/stocksoluciones/proyecto_tap_stockssoluciones/views/" + archivo
                    )
            );

            Node vista = loader.load();

            contenidoPrincipal.getChildren().setAll(vista);

            Stage ventana = (Stage) ((Node) event.getSource())
                    .getScene().getWindow();

            ventana.setTitle("StockSoluciones - " + titulo);

        } catch (IOException e) {
            System.out.println("Error al abrir pantalla: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void abrirInicio(ActionEvent event) {
        contenidoPrincipal.getChildren().setAll(vistaInicio);

        Stage ventana = (Stage) ((Node) event.getSource())
                .getScene().getWindow();

        ventana.setTitle("StockSoluciones - Panel principal");
    }

    @FXML
    private void abrirCategorias(ActionEvent event) {
        abrirVista(event, "categorias-view.fxml", "Categorías");
    }

    @FXML
    private void abrirProductos(ActionEvent event) {
        abrirVista(event, "productos-view.fxml", "Productos");
    }

    @FXML
    private void abrirMovimientos(ActionEvent event) {
        abrirVista(event, "movimientos-view.fxml", "Movimientos");
    }

    @FXML
    private void abrirHistorial(ActionEvent event) {
        abrirVista(event, "historial-view.fxml", "Historial");
    }

    @FXML
    private void abrirReportes(ActionEvent event) {
        abrirVista(event, "reporte-view.fxml", "Reportes");
    }

    @FXML
    private void abrirGraficas(ActionEvent event) {
        abrirVista(event, "grafico-view.fxml", "Gráficas");
    }

    @FXML
    private void abrirExportacionCSV(ActionEvent event) {
        abrirVista(event, "exportacion-view.fxml", "Exportar CSV");
    }

    @FXML
    private void abrirImportacionCSV(ActionEvent event) {
        abrirVista(event, "importacion-view.fxml", "Importar CSV");
    }

    @FXML
    private void abrirExportacionJSON(ActionEvent event) {
        abrirVista(event, "exportacion-json-view.fxml", "Exportar JSON");
    }

    @FXML
    private void abrirImportacionJSON(ActionEvent event) {
        abrirVista(event, "importacion-json-view.fxml", "Importar JSON");
    }
}
