
package com.stocksoluciones.proyecto_tap_stockssoluciones;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        URL ruta = HelloApplication.class.getResource(
                "/com/stocksoluciones/proyecto_tap_stockssoluciones/views/menu-view.fxml"
        );

        if (ruta == null) {
            throw new RuntimeException("No se encontró menu-view.fxml");
        }

        FXMLLoader fxmlLoader = new FXMLLoader(ruta);

        Scene scene = new Scene(fxmlLoader.load());

        stage.setTitle("StockSoluciones - Menú Principal");
        stage.setScene(scene);
        stage.setMinWidth(750);
        stage.setMinHeight(650);
        stage.show();
    }
}
