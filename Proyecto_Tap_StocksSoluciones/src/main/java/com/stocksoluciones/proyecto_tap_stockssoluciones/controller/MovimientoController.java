package com.stocksoluciones.proyecto_tap_stockssoluciones.controller;

import com.stocksoluciones.proyecto_tap_stockssoluciones.dao.MovimientoDAO;
import com.stocksoluciones.proyecto_tap_stockssoluciones.dao.ProductoDAO;
import com.stocksoluciones.proyecto_tap_stockssoluciones.model.Movimiento;
import com.stocksoluciones.proyecto_tap_stockssoluciones.model.Producto;

import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.scene.control.*;

import java.util.List;

public class MovimientoController {

    @FXML private ComboBox<Producto> cmbProducto;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtCantidad;
    @FXML private TextField txtMotivo;
    @FXML private Label lblMensaje;

    private ProductoDAO productoDAO = new ProductoDAO();
    private MovimientoDAO movimientoDAO = new MovimientoDAO();

    @FXML
    public void initialize() {

        cmbTipo.getItems().addAll("ENTRADA", "SALIDA");

        cargarProductos();

        cmbProducto.setCellFactory(lista -> new ListCell<>() {
            @Override
            protected void updateItem(Producto producto, boolean vacio) {
                super.updateItem(producto, vacio);

                if (vacio || producto == null) {
                    setText(null);
                } else {
                    setText(producto.getNombre() + " (Stock: " + producto.getStock() + ")");
                }
            }
        });

        cmbProducto.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Producto producto, boolean vacio) {
                super.updateItem(producto, vacio);

                if (vacio || producto == null) {
                    setText(null);
                } else {
                    setText(producto.getNombre() + " (Stock: " + producto.getStock() + ")");
                }
            }
        });
    }

    private void cargarProductos() {
        List<Producto> productos = productoDAO.listar();
        cmbProducto.setItems(FXCollections.observableArrayList(productos));
    }

    @FXML
    private void registrar() {

        try {
            if (cmbProducto.getValue() == null
                    || cmbTipo.getValue() == null
                    || txtCantidad.getText().trim().isEmpty()) {

                lblMensaje.setText("Completa los campos obligatorios");
                return;
            }

            int cantidad = Integer.parseInt(txtCantidad.getText());

            if (cantidad <= 0) {
                lblMensaje.setText("La cantidad debe ser mayor a cero");
                return;
            }

            Movimiento movimiento = new Movimiento(
                    cmbProducto.getValue().getIdProducto(),
                    1,
                    cmbTipo.getValue(),
                    cantidad,
                    txtMotivo.getText().trim()
            );

            if (movimientoDAO.registrar(movimiento)) {
                lblMensaje.setText("Movimiento registrado correctamente");
                cargarProductos();
                limpiar();
            } else {
                lblMensaje.setText("No se pudo registrar. Verifica el stock.");
            }

        } catch (NumberFormatException e) {
            lblMensaje.setText("La cantidad debe ser un número entero");
        }
    }

    @FXML
    private void limpiar() {
        cmbProducto.setValue(null);
        cmbTipo.setValue(null);
        txtCantidad.clear();
        txtMotivo.clear();
    }
}