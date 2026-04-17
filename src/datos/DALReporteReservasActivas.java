/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

import entidades.*;
import java.sql.*;
import java.util.*;
/**
 *
 * @author rebaz
 */

public class DALReporteReservasActivas {
    public static ArrayList<ReservaActiva> obtenerReservasActivas() {
        ArrayList<ReservaActiva> lista = new ArrayList<>();
        Connection cn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            cn = Conexion.realizarConexion();
            String sql = """
                SELECT r.reserva_id, c.nombre AS nombre_cliente, r.fecha_inicio, r.fecha_fin,
                       r.precio_total, a.nombre AS nombre_agencia
                FROM Reserva r
                JOIN Cliente c ON r.cliente_id = c.cliente_id
                JOIN Agencia a ON r.agencia_id = a.agencia_id
                WHERE r.entregado = FALSE
                  AND NOW() BETWEEN r.fecha_inicio AND r.fecha_fin
                ORDER BY r.fecha_inicio
            """;
            ps = cn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new ReservaActiva(
                    rs.getInt("reserva_id"),
                    rs.getString("nombre_cliente"),
                    rs.getTimestamp("fecha_inicio"),
                    rs.getTimestamp("fecha_fin"),
                    rs.getDouble("precio_total"),
                    rs.getString("nombre_agencia")
                ));
            }
            rs.close();
            ps.close();
            cn.close();
        } catch (Exception ex) {
            javax.swing.JOptionPane.showMessageDialog(null, ex.getMessage(), "Error al obtener reservas activas", 0);
        }
        return lista;
    }
}