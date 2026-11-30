
package com.stocksoluciones.proyecto_tap_stockssoluciones.dao;

import com.stocksoluciones.proyecto_tap_stockssoluciones.database.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.io.File;
import java.io.PrintWriter;

public class ExportacionJSONDAO {

    public void exportarProductosJSON(File archivo) {

        String sql = "SELECT * FROM productos WHERE activo = 1";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery();
             PrintWriter escritor = new PrintWriter(archivo, "UTF-8")) {

            escritor.println("[");

            boolean primero = true;

            while (rs.next()) {

                if (!primero) {
                    escritor.println(",");
                }

                escritor.println("  {");
                escritor.println("    \"codigo\": \"" + escapar(rs.getString("codigo")) + "\",");
                escritor.println("    \"nombre\": \"" + escapar(rs.getString("nombre")) + "\",");
                escritor.println("    \"descripcion\": \"" + escapar(rs.getString("descripcion")) + "\",");
                escritor.println("    \"id_categoria\": " + rs.getInt("id_categoria") + ",");
                escritor.println("    \"precio_compra\": " + rs.getDouble("precio_compra") + ",");
                escritor.println("    \"precio_venta\": " + rs.getDouble("precio_venta") + ",");
                escritor.println("    \"stock\": " + rs.getInt("stock") + ",");
                escritor.println("    \"stock_minimo\": " + rs.getInt("stock_minimo") + ",");
                escritor.println("    \"unidad\": \"" + escapar(rs.getString("unidad")) + "\"");
                escritor.print("  }");

                primero = false;
            }

            escritor.println();
            escritor.println("]");

            System.out.println("Productos exportados a JSON correctamente.");

        } catch (Exception e) {
            System.out.println("Error al exportar JSON: " + e.getMessage());
        }
    }

    private String escapar(String texto) {

        if (texto == null) {
            return "";
        }

        return texto.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }
}
