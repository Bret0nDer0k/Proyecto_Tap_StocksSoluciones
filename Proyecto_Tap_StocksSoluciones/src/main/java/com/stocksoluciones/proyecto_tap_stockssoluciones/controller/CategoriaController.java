
package com.stocksoluciones.proyecto_tap_stockssoluciones.controller;

import com.stocksoluciones.proyecto_tap_stockssoluciones.dao.CategoriaDAO;
import com.stocksoluciones.proyecto_tap_stockssoluciones.model.Categoria;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class CategoriaController {

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtDescripcion;

    @FXML
    private TableView<Categoria> tablaCategorias;

    @FXML
    private TableColumn<Categoria, Number> colId;

    @FXML
    private TableColumn<Categoria, String> colNombre;

    @FXML
    private TableColumn<Categoria, String> colDescripcion;

    @FXML
    private Label lblMensaje;

    private CategoriaDAO categoriaDAO = new CategoriaDAO();

    private ObservableList<Categoria> listaCategorias =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        colId.setCellValueFactory(datos ->
                new SimpleIntegerProperty(datos.getValue().getIdCategoria()));

        colNombre.setCellValueFactory(datos ->
                new SimpleStringProperty(datos.getValue().getNombre()));

        colDescripcion.setCellValueFactory(datos ->
                new SimpleStringProperty(datos.getValue().getDescripcion()));

        tablaCategorias.setItems(listaCategorias);

        cargarCategorias();

        tablaCategorias.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, anterior, seleccionada) -> {

                    if (seleccionada != null) {
                        txtNombre.setText(seleccionada.getNombre());
                        txtDescripcion.setText(seleccionada.getDescripcion());
                    }
                });
    }

    private void cargarCategorias() {
        listaCategorias.clear();
        listaCategorias.addAll(categoriaDAO.listar());
    }

    @FXML
    private void registrar() {

        if (txtNombre.getText().trim().isEmpty()) {
            lblMensaje.setText("Escribe el nombre de la categoria");
            return;
        }

        Categoria categoria = new Categoria(
                txtNombre.getText().trim(),
                txtDescripcion.getText().trim()
        );

        if (categoriaDAO.insertar(categoria)) {
            lblMensaje.setText("Categoria registrada correctamente");
            cargarCategorias();
            limpiar();
        } else {
            lblMensaje.setText("No se pudo registrar la categoria");
        }
    }

    @FXML
    private void modificar() {

        Categoria seleccionada =
                tablaCategorias.getSelectionModel().getSelectedItem();

        if (seleccionada == null) {
            lblMensaje.setText("Selecciona una categoria");
            return;
        }

        if (txtNombre.getText().trim().isEmpty()) {
            lblMensaje.setText("El nombre no puede estar vacio");
            return;
        }

        seleccionada.setNombre(txtNombre.getText().trim());
        seleccionada.setDescripcion(txtDescripcion.getText().trim());

        if (categoriaDAO.actualizar(seleccionada)) {
            lblMensaje.setText("Categoria modificada correctamente");
            cargarCategorias();
            limpiar();
        } else {
            lblMensaje.setText("No se pudo modificar la categoria");
        }
    }

    @FXML
    private void eliminar() {

        Categoria seleccionada =
                tablaCategorias.getSelectionModel().getSelectedItem();

        if (seleccionada == null) {
            lblMensaje.setText("Selecciona una categoria");
            return;
        }

        if (categoriaDAO.eliminar(seleccionada.getIdCategoria())) {
            lblMensaje.setText("Categoria eliminada correctamente");
            cargarCategorias();
            limpiar();
        } else {
            lblMensaje.setText("No se pudo eliminar la categoria");
        }
    }

    @FXML
    private void limpiar() {
        txtNombre.clear();
        txtDescripcion.clear();
        tablaCategorias.getSelectionModel().clearSelection();
    }
}
