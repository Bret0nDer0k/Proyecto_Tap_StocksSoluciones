
package com.stocksoluciones.proyecto_tap_stockssoluciones;

import com.stocksoluciones.proyecto_tap_stockssoluciones.database.Conexion;
import javafx.application.Application;

import java.sql.Connection;
import java.sql.SQLException;

public class Launcher {

    public static void main(String[] args) {

        try (Connection conexion = Conexion.conectar()) {
            if (conexion != null) {
                System.out.println("Base de datos conectada correctamente.");
            }
        } catch (SQLException e) {
            System.out.println("Error al cerrar conexion: " + e.getMessage());
        }

        Application.launch(HelloApplication.class, args);
    }
}
