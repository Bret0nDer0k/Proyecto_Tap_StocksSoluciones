package com.stocksoluciones.proyecto_tap_stockssoluciones.database;

import java.sql.Connection;

public class PruebaConexion {

    public static void main(String[] args) {

        Connection conexion = Conexion.conectar();

        if (conexion != null) {
            System.out.println("Conexion exitosa con MySQL");
        } else {
            System.out.println("No se pudo conectar con MySQL");
        }
    }
}