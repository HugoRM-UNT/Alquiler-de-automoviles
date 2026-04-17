/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

import entidades.*;
import java.sql.*;
import java.util.*;
import static javax.swing.JOptionPane.showMessageDialog;

/**
 *
 * @author rebaz
 */

public class DALReservaAutomovil {
    private static Connection cn = null;
    private static PreparedStatement ps = null;
    private static ResultSet rs = null;

    public static String insertarReservaAutomovil(ReservaAutomovil ra) {
        String mensaje = null, sql;
        try {
            cn = Conexion.realizarConexion();
            sql = "insert into Reserva_Automovil(reserva_id, placa, precio_alquiler, litros_inicial) values (?, ?, ?, ?)";
            ps = cn.prepareStatement(sql);
            ps.setInt(1, ra.getReservaId());
            ps.setString(2, ra.getPlaca());
            ps.setDouble(3, ra.getPrecioAlquiler());
            ps.setDouble(4, ra.getLitrosInicial());
            ps.executeUpdate();
        } catch(ClassNotFoundException | SQLException ex) {
            mensaje = ex.getMessage();
        } finally {
            try {
                ps.close();
                cn.close();
            } catch(SQLException ex) {
                mensaje = ex.getMessage();
            }
        }
        return mensaje;
    }

    public static ArrayList<ReservaAutomovil> listarReservaAutomovilPorReserva(int reservaId) {
        ArrayList<ReservaAutomovil> lista = new ArrayList<>();
        try {
            cn = Conexion.realizarConexion();
            String sql = "select * from Reserva_Automovil where reserva_id = ?";
            ps = cn.prepareStatement(sql);
            ps.setInt(1, reservaId);
            rs = ps.executeQuery();
            while(rs.next()) {
                lista.add(new ReservaAutomovil(
                    rs.getInt("reserva_id"),
                    rs.getString("placa"),
                    rs.getDouble("precio_alquiler"),
                    rs.getDouble("litros_inicial")
                ));
            }
        } catch(ClassNotFoundException | SQLException ex) {
            showMessageDialog(null, ex.getMessage(), "Error", 0);
        } finally {
            try {
                rs.close();
                ps.close();
                cn.close();
            } catch(SQLException ex) {
                showMessageDialog(null, ex.getMessage(), "Error", 0);
            }
        }
        return lista;
    }

    public static String asignarAutomovilAReserva(ReservaAutomovil ra) {
        String mensaje = null;
        CallableStatement cs = null;
        try {
            cn = Conexion.realizarConexion();
            cs = cn.prepareCall("{CALL sp_asignar_automovil_a_reserva(?, ?, ?, ?)}");
            cs.setInt(1, ra.getReservaId());
            cs.setString(2, ra.getPlaca());
            cs.setDouble(3, ra.getPrecioAlquiler());
            cs.setDouble(4, ra.getLitrosInicial());
            cs.execute();
        } catch(ClassNotFoundException | SQLException ex) {
            mensaje = ex.getMessage();
        } finally {
            try {
                if(cs != null) cs.close();
                if(cn != null) cn.close();
            } catch(SQLException ex) {
                mensaje = ex.getMessage();
            }
        }
        return mensaje;
    }

    public static ReservaAutomovil obtenerReservaAutomovil(int reservaId) {
        ReservaAutomovil resauto = null;
        try {
            cn = Conexion.realizarConexion();
            String sql = "select * from reserva_automovil where reserva_id = ?";
            ps = cn.prepareStatement(sql);
            ps.setInt(1, reservaId);
            rs = ps.executeQuery();
            if(rs.next()) {
                resauto = new ReservaAutomovil(
                        rs.getInt("reserva_id"),
                        rs.getString("placa"),
                        rs.getDouble("precio_alquiler"),
                        rs.getDouble("litros_inicial"),
                        rs.getDouble("litros_final")
                );
            }
        } catch(ClassNotFoundException | SQLException ex) {
            showMessageDialog(null, ex.getMessage(), "Error", 0);
        } finally {
            try {
                rs.close();
                ps.close();
                cn.close();
            } catch(SQLException ex) {
                showMessageDialog(null, ex.getMessage(), "Error", 0);
            }
        }
        return resauto;
    }
}
