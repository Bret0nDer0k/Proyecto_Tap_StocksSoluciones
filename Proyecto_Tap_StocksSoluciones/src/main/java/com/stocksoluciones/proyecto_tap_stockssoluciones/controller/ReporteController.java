package com.stocksoluciones.proyecto_tap_stockssoluciones.controller;

import com.stocksoluciones.proyecto_tap_stockssoluciones.dao.ReporteDAO;
import com.stocksoluciones.proyecto_tap_stockssoluciones.model.Producto;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class ReporteController {

    @FXML
    private TableView<Producto> tablaReporte;

    @FXML
    private TableColumn<Producto, String> colCodigo;

    @FXML
    private TableColumn<Producto, String> colNombre;

    @FXML
    private TableColumn<Producto, Number> colStock;

    @FXML
    private TableColumn<Producto, Number> colStockMinimo;

    @FXML
    private TableColumn<Producto, String> colUnidad;

    @FXML
    private Label lblMensaje;

    private ObservableList<Producto> listaProductos = FXCollections.observableArrayList();

    private ReporteDAO reporteDAO = new ReporteDAO();

    @FXML
    public void initialize() {

        colCodigo.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getCodigo()));

        colNombre.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getNombre()));

        colStock.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getStock()));

        colStockMinimo.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getStockMinimo()));

        colUnidad.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getUnidad()));

        tablaReporte.setItems(listaProductos);

        actualizar();
    }

    @FXML
    public void actualizar() {

        listaProductos.clear();
        listaProductos.addAll(reporteDAO.listarStockBajo());

        lblMensaje.setText("Productos con stock bajo: " + listaProductos.size());
    }
}