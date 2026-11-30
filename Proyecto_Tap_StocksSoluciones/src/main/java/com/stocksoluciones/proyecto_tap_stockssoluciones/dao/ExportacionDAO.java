package com.stocksoluciones.proyecto_tap_stockssoluciones.dao;

import com.stocksoluciones.proyecto_tap_stockssoluciones.database.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.io.File;
import java.io.PrintWriter;

public class ExportacionDAO {

    public void exportarProductosCSV(File archivo) {

        String sql = "SELECT codigo, nombre, descripcion, precio_compra, precio_venta, stock, stock_minimo, unidad FROM productos WHERE activo = 1";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery();
             PrintWriter escritor = new PrintWriter(archivo, "UTF-8")) {

            escritor.println("Codigo,Nombre,Descripcion,Precio compra,Precio venta,Stock,Stock minimo,Unidad");

            while (rs.next()) {

                escritor.println(
                        rs.getString("codigo") + "," +
                                rs.getString("nombre") + "," +
                                rs.getString("descripcion") + "," +
                                rs.getDouble("precio_compra") + "," +
                                rs.getDouble("precio_venta") + "," +
                                rs.getInt("stock") + "," +
                                rs.getInt("stock_minimo") + "," +
                                rs.getString("unidad")
                );
            }

            System.out.println("Productos exportados correctamente.");

        } catch (Exception e) {
            System.out.println("Error al exportar productos: " + e.getMessage());
        }
    }
}