package com.stocksoluciones.proyecto_tap_stockssoluciones.controller;

import com.stocksoluciones.proyecto_tap_stockssoluciones.dao.ReporteDAO;
import com.stocksoluciones.proyecto_tap_stockssoluciones.model.Producto;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.chart.PieChart.Data;

import java.util.List;

public class GraficoController {

    @FXML
    private BarChart<String, Number> graficoBarras;

    @FXML
    private PieChart graficoCircular;

    private ReporteDAO reporteDAO = new ReporteDAO();

    @FXML
    public void initialize() {

        List<Producto> productos = reporteDAO.listarTodosLosProductos();

        XYChart.Series<String, Number> serie = new XYChart.Series<>();
        serie.setName("Existencias");

        for (Producto producto : productos) {

            serie.getData().add(
                    new XYChart.Data<>(
                            producto.getNombre(),
                            producto.getStock()
                    )
            );

            graficoCircular.getData().add(
                    new PieChart.Data(
                            producto.getNombre(),
                            producto.getStock()
                    )
            );
        }

        graficoBarras.getData().add(serie);
    }
}