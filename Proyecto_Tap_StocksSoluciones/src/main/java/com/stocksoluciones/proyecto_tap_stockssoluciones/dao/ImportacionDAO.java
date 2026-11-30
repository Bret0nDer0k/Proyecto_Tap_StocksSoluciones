
package com.stocksoluciones.proyecto_tap_stockssoluciones.dao;

import com.stocksoluciones.proyecto_tap_stockssoluciones.database.Conexion;
import com.stocksoluciones.proyecto_tap_stockssoluciones.model.Producto;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class ImportacionDAO {

    public int importarProductosCSV(File archivo) {
        int importados = 0;

        String sql = "INSERT INTO productos "
                + "(codigo, nombre, descripcion, id_categoria, precio_compra, precio_venta, stock, stock_minimo, unidad, activo) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexion.conectar();
             BufferedReader lector = new BufferedReader(new FileReader(archivo));
             PreparedStatement ps = con.prepareStatement(sql)) {

            String linea;
            lector.readLine(); // Saltar encabezados

            while ((linea = lector.readLine()) != null) {
                String[] datos = linea.split(",", -1);

                if (datos.length != 9) {
                    continue;
                }

                try {
                    Producto producto = new Producto();

                    producto.setCodigo(datos[0].trim());
                    producto.setNombre(datos[1].trim());
                    producto.setDescripcion(datos[2].trim());
                    producto.setIdCategoria(1);
                    producto.setPrecioCompra(Double.parseDouble(datos[3].trim()));
                    producto.setPrecioVenta(Double.parseDouble(datos[4].trim()));
                    producto.setStock(Integer.parseInt(datos[5].trim()));
                    producto.setStockMinimo(Integer.parseInt(datos[6].trim()));
                    producto.setUnidad(datos[7].trim());

                    // El archivo exportado tiene 8 columnas de datos.
                    // Se valida el formato antes de insertar.
                    ps.setString(1, producto.getCodigo());
                    ps.setString(2, producto.getNombre());
                    ps.setString(3, producto.getDescripcion());
                    ps.setInt(4, producto.getIdCategoria());
                    ps.setDouble(5, producto.getPrecioCompra());
                    ps.setDouble(6, producto.getPrecioVenta());
                    ps.setInt(7, producto.getStock());
                    ps.setInt(8, producto.getStockMinimo());
                    ps.setString(9, producto.getUnidad());
                    ps.setBoolean(10, true);

                    ps.executeUpdate();
                    importados++;

                } catch (Exception e) {
                    System.out.println("Fila omitida: " + e.getMessage());
                }
            }

        } catch (Exception e) {
            System.out.println("Error al importar: " + e.getMessage());
        }

        return importados;
    }
}
