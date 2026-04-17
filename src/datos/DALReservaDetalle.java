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

public class DALReservaDetalle {
    public static ArrayList<ReservaDetalle> listarReservasDetalle() {
        ArrayList<ReservaDetalle> lista = new ArrayList<>();
        try {
            Connection cn = Conexion.realizarConexion();
            String sql = """
                SELECT r.reserva_id, c.nombre AS nombre_cliente, r.fecha_inicio, r.fecha_fin,
                       r.precio_total, r.entregado, a.placa, a.modelo, ra.precio_alquiler, ra.litros_inicial
                FROM Reserva r
                JOIN Cliente c ON r.cliente_id = c.cliente_id
                JOIN Reserva_Automovil ra ON r.reserva_id = ra.reserva_id
                JOIN Automovil a ON ra.placa = a.placa
                ORDER BY r.reserva_id
            """;
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new ReservaDetalle(
                    rs.getInt("reserva_id"),
                    rs.getString("nombre_cliente"),
                    rs.getTimestamp("fecha_inicio"),
                    rs.getTimestamp("fecha_fin"),
                    rs.getBigDecimal("precio_total"),
                    rs.getBoolean("entregado"),
                    rs.getString("placa"),
                    rs.getString("modelo"),
                    rs.getBigDecimal("precio_alquiler"),
                    rs.getBigDecimal("litros_inicial")
                ));
            }
            rs.close();
            ps.close();
            cn.close();
        } catch (Exception ex) {
            javax.swing.JOptionPane.showMessageDialog(null, ex.getMessage(), "Error al listar reservas con autos", 0);
        }
        return lista;
    }
}