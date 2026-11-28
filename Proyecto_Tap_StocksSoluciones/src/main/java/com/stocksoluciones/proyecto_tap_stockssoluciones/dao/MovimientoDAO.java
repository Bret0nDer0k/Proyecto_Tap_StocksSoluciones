package com.stocksoluciones.proyecto_tap_stockssoluciones.dao;

import com.stocksoluciones.proyecto_tap_stockssoluciones.database.Conexion;
import com.stocksoluciones.proyecto_tap_stockssoluciones.model.Movimiento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MovimientoDAO {

    public boolean registrar(Movimiento movimiento) {

        if (movimiento.getCantidad() <= 0) {
            return false;
        }

        Connection con = Conexion.conectar();

        if (con == null) {
            return false;
        }

        try {
            con.setAutoCommit(false);

            String sqlStock;

            if (movimiento.getTipo().equals("ENTRADA")) {
                sqlStock = "UPDATE productos SET stock = stock + ? WHERE id_producto = ?";
            } else {
                sqlStock = "UPDATE productos SET stock = stock - ? WHERE id_producto = ? AND stock >= ?";
            }

            try (PreparedStatement psStock = con.prepareStatement(sqlStock)) {

                psStock.setInt(1, movimiento.getCantidad());
                psStock.setInt(2, movimiento.getIdProducto());

                if (movimiento.getTipo().equals("SALIDA")) {
                    psStock.setInt(3, movimiento.getCantidad());
                }

                if (psStock.executeUpdate() == 0) {
                    con.rollback();
                    con.setAutoCommit(true);
                    return false;
                }
            }

            String sqlMovimiento = "INSERT INTO movimientos (id_producto, id_usuario, tipo, cantidad, motivo) VALUES (?, ?, ?, ?, ?)";

            try (PreparedStatement psMovimiento = con.prepareStatement(sqlMovimiento)) {

                psMovimiento.setInt(1, movimiento.getIdProducto());
                psMovimiento.setInt(2, movimiento.getIdUsuario());
                psMovimiento.setString(3, movimiento.getTipo());
                psMovimiento.setInt(4, movimiento.getCantidad());
                psMovimiento.setString(5, movimiento.getMotivo());

                psMovimiento.executeUpdate();
            }

            con.commit();
            con.setAutoCommit(true);

            return true;

        } catch (SQLException e) {

            try {
                con.rollback();
                con.setAutoCommit(true);
            } catch (SQLException ex) {
                System.out.println("Error al deshacer movimiento: " + ex.getMessage());
            }

            System.out.println("Error al registrar movimiento: " + e.getMessage());
            return false;
        }
    }

    public List<Movimiento> listarHistorial() {

        List<Movimiento> lista = new ArrayList<>();

        String sql = "SELECT m.*, p.nombre AS nombre_producto, u.nombre AS nombre_usuario " +
                "FROM movimientos m " +
                "INNER JOIN productos p ON m.id_producto = p.id_producto " +
                "INNER JOIN usuarios u ON m.id_usuario = u.id_usuario " +
                "ORDER BY m.fecha DESC";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Movimiento movimiento = new Movimiento();

                movimiento.setIdMovimiento(rs.getInt("id_movimiento"));
                movimiento.setIdProducto(rs.getInt("id_producto"));
                movimiento.setIdUsuario(rs.getInt("id_usuario"));
                movimiento.setTipo(rs.getString("tipo"));
                movimiento.setCantidad(rs.getInt("cantidad"));
                movimiento.setFecha(rs.getTimestamp("fecha"));
                movimiento.setMotivo(rs.getString("motivo"));

                movimiento.setNombreProducto(rs.getString("nombre_producto"));
                movimiento.setNombreUsuario(rs.getString("nombre_usuario"));

                lista.add(movimiento);
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar historial: " + e.getMessage());
        }

        return lista;
    }
}