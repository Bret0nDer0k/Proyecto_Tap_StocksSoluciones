package com.stocksoluciones.proyecto_tap_stockssoluciones.dao;

import com.stocksoluciones.proyecto_tap_stockssoluciones.database.Conexion;
import com.stocksoluciones.proyecto_tap_stockssoluciones.model.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReporteDAO {

    public List<Producto> listarStockBajo() {

        List<Producto> lista = new ArrayList<>();

        String sql = "SELECT * FROM productos WHERE stock <= stock_minimo AND activo = 1";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Producto producto = new Producto();

                producto.setIdProducto(rs.getInt("id_producto"));
                producto.setCodigo(rs.getString("codigo"));
                producto.setNombre(rs.getString("nombre"));
                producto.setDescripcion(rs.getString("descripcion"));
                producto.setIdCategoria(rs.getInt("id_categoria"));
                producto.setPrecioCompra(rs.getDouble("precio_compra"));
                producto.setPrecioVenta(rs.getDouble("precio_venta"));
                producto.setStock(rs.getInt("stock"));
                producto.setStockMinimo(rs.getInt("stock_minimo"));
                producto.setUnidad(rs.getString("unidad"));
                producto.setActivo(rs.getBoolean("activo"));

                lista.add(producto);
            }

        } catch (SQLException e) {
            System.out.println("Error al generar reporte: " + e.getMessage());
        }

        return lista;
    }
    public List<Producto> listarTodosLosProductos() {

        List<Producto> lista = new ArrayList<>();

        String sql = "SELECT * FROM productos WHERE activo = 1";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Producto producto = new Producto();

                producto.setIdProducto(rs.getInt("id_producto"));
                producto.setCodigo(rs.getString("codigo"));
                producto.setNombre(rs.getString("nombre"));
                producto.setDescripcion(rs.getString("descripcion"));
                producto.setIdCategoria(rs.getInt("id_categoria"));
                producto.setPrecioCompra(rs.getDouble("precio_compra"));
                producto.setPrecioVenta(rs.getDouble("precio_venta"));
                producto.setStock(rs.getInt("stock"));
                producto.setStockMinimo(rs.getInt("stock_minimo"));
                producto.setUnidad(rs.getString("unidad"));
                producto.setActivo(rs.getBoolean("activo"));

                lista.add(producto);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar productos para gráfico: " + e.getMessage());
        }

        return lista;
    }
}