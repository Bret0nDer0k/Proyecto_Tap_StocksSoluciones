
package com.stocksoluciones.proyecto_tap_stockssoluciones.controller;

import com.stocksoluciones.proyecto_tap_stockssoluciones.dao.ProductoDAO;
import com.stocksoluciones.proyecto_tap_stockssoluciones.dao.CategoriaDAO;
import com.stocksoluciones.proyecto_tap_stockssoluciones.model.Producto;
import com.stocksoluciones.proyecto_tap_stockssoluciones.model.Categoria;

import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleDoubleProperty;

import java.util.List;

public class ProductoController {

    @FXML private TextField txtCodigo;
    @FXML private TextField txtNombre;
    @FXML private TextField txtDescripcion;
    @FXML private TextField txtPrecioCompra;
    @FXML private TextField txtPrecioVenta;
    @FXML private TextField txtStock;
    @FXML private TextField txtStockMinimo;

    @FXML private ComboBox<Categoria> cmbCategoria;
    @FXML private ComboBox<String> cmbUnidad;

    @FXML private TableView<Producto> tablaProductos;
    @FXML private TableColumn<Producto, Number> colId;
    @FXML private TableColumn<Producto, String> colCodigo;
    @FXML private TableColumn<Producto, String> colNombre;
    @FXML private TableColumn<Producto, String> colCategoria;
    @FXML private TableColumn<Producto, Number> colCompra;
    @FXML private TableColumn<Producto, Number> colVenta;
    @FXML private TableColumn<Producto, Number> colStock;
    @FXML private TableColumn<Producto, String> colUnidad;

    @FXML private Label lblMensaje;

    private ProductoDAO productoDAO = new ProductoDAO();
    private CategoriaDAO categoriaDAO = new CategoriaDAO();

    private ObservableList<Producto> listaProductos =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        colId.setCellValueFactory(datos ->
                new SimpleIntegerProperty(datos.getValue().getIdProducto()));

        colCodigo.setCellValueFactory(datos ->
                new SimpleStringProperty(datos.getValue().getCodigo()));

        colNombre.setCellValueFactory(datos ->
                new SimpleStringProperty(datos.getValue().getNombre()));

        colCategoria.setCellValueFactory(datos ->
                new SimpleStringProperty(
                        String.valueOf(datos.getValue().getIdCategoria())));

        colCompra.setCellValueFactory(datos ->
                new SimpleDoubleProperty(datos.getValue().getPrecioCompra()));

        colVenta.setCellValueFactory(datos ->
                new SimpleDoubleProperty(datos.getValue().getPrecioVenta()));

        colStock.setCellValueFactory(datos ->
                new SimpleIntegerProperty(datos.getValue().getStock()));

        colUnidad.setCellValueFactory(datos ->
                new SimpleStringProperty(datos.getValue().getUnidad()));

        tablaProductos.setItems(listaProductos);

        cmbUnidad.getItems().addAll(
                "pieza", "paquete", "litro", "kilogramo", "gramo",
                "botella", "caja", "bolsa"
        );

        cargarCategorias();
        cargarProductos();

        tablaProductos.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, anterior, seleccionado) -> {
                    if (seleccionado != null) {
                        mostrarProducto(seleccionado);
                    }
                });
    }

    private void cargarCategorias() {
        cmbCategoria.getItems().clear();

        List<Categoria> categorias = categoriaDAO.listar();

        cmbCategoria.getItems().addAll(categorias);

        cmbCategoria.setCellFactory(lista -> new ListCell<>() {
            @Override
            protected void updateItem(Categoria categoria, boolean vacio) {
                super.updateItem(categoria, vacio);

                if (vacio || categoria == null) {
                    setText(null);
                } else {
                    setText(categoria.getNombre());
                }
            }
        });

        cmbCategoria.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Categoria categoria, boolean vacio) {
                super.updateItem(categoria, vacio);

                if (vacio || categoria == null) {
                    setText(null);
                } else {
                    setText(categoria.getNombre());
                }
            }
        });
    }

    private void cargarProductos() {
        listaProductos.clear();
        listaProductos.addAll(productoDAO.listar());
    }

    private void mostrarProducto(Producto producto) {
        txtCodigo.setText(producto.getCodigo());
        txtNombre.setText(producto.getNombre());
        txtDescripcion.setText(producto.getDescripcion());
        txtPrecioCompra.setText(String.valueOf(producto.getPrecioCompra()));
        txtPrecioVenta.setText(String.valueOf(producto.getPrecioVenta()));
        txtStock.setText(String.valueOf(producto.getStock()));
        txtStockMinimo.setText(String.valueOf(producto.getStockMinimo()));
        cmbUnidad.setValue(producto.getUnidad());

        for (Categoria categoria : cmbCategoria.getItems()) {
            if (categoria.getIdCategoria() == producto.getIdCategoria()) {
                cmbCategoria.setValue(categoria);
                break;
            }
        }
    }

    private Producto obtenerProductoFormulario() {

        if (txtCodigo.getText().trim().isEmpty()
                || txtNombre.getText().trim().isEmpty()
                || txtPrecioCompra.getText().trim().isEmpty()
                || txtPrecioVenta.getText().trim().isEmpty()
                || txtStock.getText().trim().isEmpty()
                || txtStockMinimo.getText().trim().isEmpty()
                || cmbCategoria.getValue() == null
                || cmbUnidad.getValue() == null) {

            throw new IllegalArgumentException(
                    "Completa todos los campos obligatorios");
        }

        double precioCompra = Double.parseDouble(
                txtPrecioCompra.getText().trim());

        double precioVenta = Double.parseDouble(
                txtPrecioVenta.getText().trim());

        int stock = Integer.parseInt(txtStock.getText().trim());

        int stockMinimo = Integer.parseInt(
                txtStockMinimo.getText().trim());

        if (precioCompra < 0 || precioVenta < 0) {
            throw new IllegalArgumentException(
                    "Los precios no pueden ser negativos");
        }

        if (stock < 0 || stockMinimo < 0) {
            throw new IllegalArgumentException(
                    "Las cantidades no pueden ser negativas");
        }

        Producto producto = new Producto(
                txtCodigo.getText().trim(),
                txtNombre.getText().trim(),
                txtDescripcion.getText().trim(),
                cmbCategoria.getValue().getIdCategoria(),
                precioCompra,
                precioVenta,
                stock,
                stockMinimo,
                cmbUnidad.getValue()
        );

        return producto;
    }



    @FXML
    private void registrar() {
        try {
            Producto producto = obtenerProductoFormulario();

            if (productoDAO.insertar(producto)) {
                lblMensaje.setText("Producto registrado correctamente");
                cargarProductos();
                limpiar();
            } else {
                lblMensaje.setText("No se pudo registrar. Verifica que el código no exista");
            }

        } catch (NumberFormatException e) {
            lblMensaje.setText("Verifica que los precios y cantidades sean números válidos");
        } catch (IllegalArgumentException e) {
            lblMensaje.setText(e.getMessage());
        }
    }



    @FXML
    private void modificar() {
        Producto seleccionado =
                tablaProductos.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            lblMensaje.setText("Selecciona un producto");
            return;
        }

        try {
            Producto producto = obtenerProductoFormulario();

            seleccionado.setCodigo(producto.getCodigo());
            seleccionado.setNombre(producto.getNombre());
            seleccionado.setDescripcion(producto.getDescripcion());
            seleccionado.setIdCategoria(producto.getIdCategoria());
            seleccionado.setPrecioCompra(producto.getPrecioCompra());
            seleccionado.setPrecioVenta(producto.getPrecioVenta());
            seleccionado.setStock(producto.getStock());
            seleccionado.setStockMinimo(producto.getStockMinimo());
            seleccionado.setUnidad(producto.getUnidad());

            if (productoDAO.actualizar(seleccionado)) {
                lblMensaje.setText("Producto modificado correctamente");
                cargarProductos();
                limpiar();
            } else {
                lblMensaje.setText("No se pudo modificar. Verifica que el código no exista");
            }

        } catch (NumberFormatException e) {
            lblMensaje.setText("Verifica que los precios y cantidades sean números válidos");
        } catch (IllegalArgumentException e) {
            lblMensaje.setText(e.getMessage());
        }
    }



    @FXML
    private void eliminar() {
        Producto seleccionado =
                tablaProductos.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            lblMensaje.setText("Selecciona un producto");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("Desactivar producto");
        confirmacion.setContentText(
                "¿Estás seguro de que deseas desactivar el producto "
                        + seleccionado.getNombre() + "?");

        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL)
                == ButtonType.OK) {

            if (productoDAO.eliminar(seleccionado.getIdProducto())) {
                lblMensaje.setText("Producto desactivado correctamente");
                cargarProductos();
                limpiar();
            } else {
                lblMensaje.setText("No se pudo desactivar el producto");
            }
        }
    }


    @FXML
    private void limpiar() {
        txtCodigo.clear();
        txtNombre.clear();
        txtDescripcion.clear();
        txtPrecioCompra.clear();
        txtPrecioVenta.clear();
        txtStock.clear();
        txtStockMinimo.clear();

        cmbCategoria.setValue(null);
        cmbUnidad.setValue(null);

        tablaProductos.getSelectionModel().clearSelection();
    }
}
