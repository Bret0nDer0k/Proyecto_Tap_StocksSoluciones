package com.stocksoluciones.proyecto_tap_stockssoluciones.controller;

import com.stocksoluciones.proyecto_tap_stockssoluciones.dao.MovimientoDAO;
import com.stocksoluciones.proyecto_tap_stockssoluciones.model.Movimiento;

import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;

import java.text.SimpleDateFormat;
import java.util.List;

public class HistorialController {

    @FXML private TableView<Movimiento> tablaHistorial;
    @FXML private TableColumn<Movimiento, Number> colId;
    @FXML private TableColumn<Movimiento, String> colFecha;
    @FXML private TableColumn<Movimiento, String> colProducto;
    @FXML private TableColumn<Movimiento, String> colTipo;
    @FXML private TableColumn<Movimiento, Number> colCantidad;
    @FXML private TableColumn<Movimiento, String> colUsuario;
    @FXML private TableColumn<Movimiento, String> colMotivo;
    @FXML private Label lblMensaje;

    private MovimientoDAO movimientoDAO = new MovimientoDAO();

    private ObservableList<Movimiento> listaMovimientos =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        colId.setCellValueFactory(datos ->
                new javafx.beans.property.SimpleIntegerProperty(
                        datos.getValue().getIdMovimiento()));

        colFecha.setCellValueFactory(datos ->
                new javafx.beans.property.SimpleStringProperty(
                        datos.getValue().getFecha() == null ? "" :
                                new SimpleDateFormat("dd/MM/yyyy HH:mm:ss")
                                        .format(datos.getValue().getFecha())));

        colProducto.setCellValueFactory(datos ->
                new javafx.beans.property.SimpleStringProperty(
                        datos.getValue().getNombreProducto()));

        colTipo.setCellValueFactory(datos ->
                new javafx.beans.property.SimpleStringProperty(
                        datos.getValue().getTipo()));

        colCantidad.setCellValueFactory(datos ->
                new javafx.beans.property.SimpleIntegerProperty(
                        datos.getValue().getCantidad()));

        colUsuario.setCellValueFactory(datos ->
                new javafx.beans.property.SimpleStringProperty(
                        datos.getValue().getNombreUsuario()));

        colMotivo.setCellValueFactory(datos ->
                new javafx.beans.property.SimpleStringProperty(
                        datos.getValue().getMotivo()));

        tablaHistorial.setItems(listaMovimientos);

        actualizar();
    }

    @FXML
    private void actualizar() {

        listaMovimientos.clear();

        List<Movimiento> movimientos = movimientoDAO.listarHistorial();
        listaMovimientos.addAll(movimientos);

        lblMensaje.setText("Movimientos registrados: " + listaMovimientos.size());
    }
}