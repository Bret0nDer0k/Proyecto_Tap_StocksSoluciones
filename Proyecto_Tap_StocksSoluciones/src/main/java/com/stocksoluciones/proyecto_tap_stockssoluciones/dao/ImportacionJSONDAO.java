
package com.stocksoluciones.proyecto_tap_stockssoluciones.dao;

import com.stocksoluciones.proyecto_tap_stockssoluciones.database.Conexion;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class ImportacionJSONDAO {

    public int importarProductosJSON(File archivo) {

        int importados = 0;

        String sql = "INSERT INTO productos "
                + "(codigo, nombre, descripcion, id_categoria, precio_compra, precio_venta, stock, stock_minimo, unidad, activo) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexion.conectar();
             BufferedReader lector = new BufferedReader(new FileReader(archivo));
             PreparedStatement ps = con.prepareStatement(sql)) {

            String linea;

            String codigo = "";
            String nombre = "";
            String descripcion = "";
            String unidad = "";
            int idCategoria = 0;
            double precioCompra = 0;
            double precioVenta = 0;
            int stock = 0;
            int stockMinimo = 0;

            while ((linea = lector.readLine()) != null) {

                linea = linea.trim();

                if (linea.startsWith("\"codigo\":")) {
                    codigo = obtenerTexto(linea);
                } else if (linea.startsWith("\"nombre\":")) {
                    nombre = obtenerTexto(linea);
                } else if (linea.startsWith("\"descripcion\":")) {
                    descripcion = obtenerTexto(linea);
                } else if (linea.startsWith("\"id_categoria\":")) {
                    idCategoria = Integer.parseInt(obtenerNumero(linea));
                } else if (linea.startsWith("\"precio_compra\":")) {
                    precioCompra = Double.parseDouble(obtenerNumero(linea));
                } else if (linea.startsWith("\"precio_venta\":")) {
                    precioVenta = Double.parseDouble(obtenerNumero(linea));
                } else if (linea.startsWith("\"stock\":")) {
                    stock = Integer.parseInt(obtenerNumero(linea));
                } else if (linea.startsWith("\"stock_minimo\":")) {
                    stockMinimo = Integer.parseInt(obtenerNumero(linea));
                } else if (linea.startsWith("\"unidad\":")) {
                    unidad = obtenerTexto(linea);
                } else if (linea.startsWith("}")) {

                    try {
                        ps.setString(1, codigo);
                        ps.setString(2, nombre);
                        ps.setString(3, descripcion);
                        ps.setInt(4, idCategoria);
                        ps.setDouble(5, precioCompra);
                        ps.setDouble(6, precioVenta);
                        ps.setInt(7, stock);
                        ps.setInt(8, stockMinimo);
                        ps.setString(9, unidad);
                        ps.setBoolean(10, true);

                        ps.executeUpdate();
                        importados++;

                    } catch (Exception e) {
                        System.out.println("Producto omitido: " + codigo);
                    }

                    codigo = "";
                    nombre = "";
                    descripcion = "";
                    unidad = "";
                    idCategoria = 0;
                    precioCompra = 0;
                    precioVenta = 0;
                    stock = 0;
                    stockMinimo = 0;
                }
            }

        } catch (Exception e) {
            System.out.println("Error al importar JSON: " + e.getMessage());
        }

        return importados;
    }

    private String obtenerTexto(String linea) {

        int inicio = linea.indexOf(":") + 1;
        String valor = linea.substring(inicio).trim();

        if (valor.endsWith(",")) {
            valor = valor.substring(0, valor.length() - 1);
        }

        valor = valor.substring(1, valor.length() - 1);

        return valor.replace("\\n", "\n")
                .replace("\\r", "\r")
                .replace("\\\"", "\"")
                .replace("\\\\", "\\");
    }

    private String obtenerNumero(String linea) {

        int inicio = linea.indexOf(":") + 1;
        String valor = linea.substring(inicio).trim();

        if (valor.endsWith(",")) {
            valor = valor.substring(0, valor.length() - 1);
        }

        return valor;
    }
}
